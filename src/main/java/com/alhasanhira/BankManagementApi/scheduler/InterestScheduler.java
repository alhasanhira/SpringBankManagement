package com.alhasanhira.BankManagementApi.scheduler;

import com.alhasanhira.BankManagementApi.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class InterestScheduler {
    private static final Logger log = LoggerFactory.getLogger(InterestScheduler.class);

    private final AccountService accountService;

    public InterestScheduler(AccountService accountService) {
        this.accountService = accountService;
    }

    @Scheduled(cron = "${bank.interest.cron}")
    public void payInterest() {
        int credited = accountService.applyDueInterest();
        log.info("Interest job finished: {} account(s) credited", credited);
    }
}