package com.insurance.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
	private static final AtomicInteger userId =
            new AtomicInteger(0);

    private static final AtomicInteger categoryId =
            new AtomicInteger(0);

    private static final AtomicInteger subCategoryId =
            new AtomicInteger(100);

    private static final AtomicInteger policyId =
            new AtomicInteger(1000);

    private static final AtomicInteger applicationId =
            new AtomicInteger(5000);

    public static int generateUserId() {
        return userId.incrementAndGet();
    }

    public static int generateCategoryId() {
        return categoryId.incrementAndGet();
    }

    public static int generateSubCategoryId() {
        return subCategoryId.incrementAndGet();
    }

    public static int generatePolicyId() {
        return policyId.incrementAndGet();
    }

    public static int generateApplicationId() {
        return applicationId.incrementAndGet();
    }


}
