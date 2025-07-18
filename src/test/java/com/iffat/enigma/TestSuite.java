package com.iffat.enigma;

import com.iffat.enigma.controller.*;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({MerchantControllerTest.class, StallControllerTest.class, StorageLocationControllerTest.class, StorageTransactionControllerTest.class, PaymentControllerTest.class})
public class TestSuite {
}
