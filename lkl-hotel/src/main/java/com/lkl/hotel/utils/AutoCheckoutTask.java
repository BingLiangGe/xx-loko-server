package com.lkl.hotel.utils;

import com.lkl.hotel.service.ILiveOrderService;
import com.lkl.hotel.service.impl.LiveOrderServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
//@EnableScheduling//这个要打开才能执行
public class AutoCheckoutTask {

    private static final Logger log = LoggerFactory.getLogger(AutoCheckoutTask.class);
    @Autowired
    private ILiveOrderService liveOrderService;

    /**
     * 每小时整点执行自动退房
     */

//    @Scheduled(fixedDelay = 30 * 60 * 1000) // 30分钟
    @Scheduled(cron = "0 0 * * * ?")//小时执行一次
//    @Scheduled(fixedDelay = 1 * 10 * 1000)
    public void autoCheckoutJob() {
        try {
            System.out.println("开始执行自动退房任务");
            liveOrderService.autoCheckoutExpiredOrders();
        } catch (Exception e) {
            log.error("自动退房定时任务异常", e);
        }
    }
}