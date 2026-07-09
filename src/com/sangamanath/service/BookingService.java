package com.sangamanath.service;

import java.util.List;

import com.sangamanath.beans.HistoryBean;
import com.sangamanath.beans.TrainException;

public interface BookingService {

	public List<HistoryBean> getAllBookingsByCustomerId(String customerEmailId) throws TrainException;

	public HistoryBean createHistory(HistoryBean bookingDetails) throws TrainException;

}
