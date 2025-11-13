package com.sarthak.projects.airBnbApp.service;

import com.sarthak.projects.airBnbApp.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);

}
