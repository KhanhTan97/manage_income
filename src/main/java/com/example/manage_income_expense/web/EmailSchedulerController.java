package com.example.manage_income_expense.web;

import com.example.manage_income_expense.payload.EmailRequest;
import com.example.manage_income_expense.payload.EmailResponse;
import com.example.manage_income_expense.quartz.job.EmailJob;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.ZonedDateTime;
import java.util.Date;
import java.util.UUID;

@Slf4j
@RestController
public class EmailSchedulerController {
    @Autowired
    private Scheduler scheduler;

    @PostMapping("/schedule/email")
    public ResponseEntity<EmailResponse> scheduleEmail(@Valid @RequestBody EmailRequest request) {
            try {
                ZonedDateTime dateTime = ZonedDateTime.of(request.getDateTime(), request.getTimeZone());
                if(dateTime.isBefore(ZonedDateTime.now())) {
                    EmailResponse emailResponse = new EmailResponse(false,
                            "Date Time must be after current time");
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body(emailResponse);

                }

                JobDetail jobDetail = buildJobDetail(request);
                Trigger trigger = buildTrigger(jobDetail, dateTime);

                scheduler.scheduleJob(jobDetail, trigger);

                EmailResponse emailResponse = new EmailResponse(true, jobDetail.getKey().getName(), jobDetail.getKey().getGroup(),
                        "Email Scheduled Successfully!");

                return ResponseEntity.ok(emailResponse);
            } catch(SchedulerException se) {
                log.error("Error while scheduling email: ", se);
                EmailResponse emailResponse = new EmailResponse(false,
                        "Error while scheduling email. Please try again!");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(emailResponse);
            }
    }

    @GetMapping("/get/mail")
    public ResponseEntity<String> getApiTest() {
        return ResponseEntity.ok("Get API Test - Pass");
    }

    private JobDetail buildJobDetail(EmailRequest request) {
        JobDataMap jobDataMap = new JobDataMap();

        jobDataMap.put("email", request.getEmail());
        jobDataMap.put("subject", request.getSubject());
        jobDataMap.put("body", request.getBody());

        return JobBuilder.newJob(EmailJob.class)
                .withIdentity(UUID.randomUUID().toString(), "email-jobs")
                .withDescription(request.getDescription())
                .usingJobData(jobDataMap)
                .storeDurably()
                .build();
    }

    private Trigger buildTrigger(JobDetail jobDetail, ZonedDateTime startAt) {
        return TriggerBuilder.newTrigger()
                .forJob(jobDetail)
                .withIdentity(jobDetail.getKey().getName(), "email-trigger")
                .withDescription("Trigger for scheduled email")
                .startAt(Date.from(startAt.toInstant()))
                .withSchedule(SimpleScheduleBuilder.simpleSchedule().withMisfireHandlingInstructionFireNow())
                .build();
    }
}
