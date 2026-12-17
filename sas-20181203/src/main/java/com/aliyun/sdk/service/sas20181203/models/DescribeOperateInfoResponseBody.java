// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeOperateInfoResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeOperateInfoResponseBody</p>
 */
public class DescribeOperateInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DateArray")
    private java.util.List<String> dateArray;

    @com.aliyun.core.annotation.NameInMap("HealthCheckAaggregatValueArray")
    private java.util.List<String> healthCheckAaggregatValueArray;

    @com.aliyun.core.annotation.NameInMap("HealthCheckDealedCount")
    private Integer healthCheckDealedCount;

    @com.aliyun.core.annotation.NameInMap("HealthCheckValueArray")
    private java.util.List<String> healthCheckValueArray;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SecurityEventDealedCount")
    private Integer securityEventDealedCount;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("SuspEventAaggregatValueArray")
    private java.util.List<String> suspEventAaggregatValueArray;

    @com.aliyun.core.annotation.NameInMap("SuspEventValueArray")
    private java.util.List<String> suspEventValueArray;

    @com.aliyun.core.annotation.NameInMap("VulAaggregatValueArray")
    private java.util.List<String> vulAaggregatValueArray;

    @com.aliyun.core.annotation.NameInMap("VulValueArray")
    private java.util.List<String> vulValueArray;

    @com.aliyun.core.annotation.NameInMap("VulnerabilityDealedCount")
    private Integer vulnerabilityDealedCount;

    private DescribeOperateInfoResponseBody(Builder builder) {
        this.dateArray = builder.dateArray;
        this.healthCheckAaggregatValueArray = builder.healthCheckAaggregatValueArray;
        this.healthCheckDealedCount = builder.healthCheckDealedCount;
        this.healthCheckValueArray = builder.healthCheckValueArray;
        this.requestId = builder.requestId;
        this.securityEventDealedCount = builder.securityEventDealedCount;
        this.success = builder.success;
        this.suspEventAaggregatValueArray = builder.suspEventAaggregatValueArray;
        this.suspEventValueArray = builder.suspEventValueArray;
        this.vulAaggregatValueArray = builder.vulAaggregatValueArray;
        this.vulValueArray = builder.vulValueArray;
        this.vulnerabilityDealedCount = builder.vulnerabilityDealedCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeOperateInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dateArray
     */
    public java.util.List<String> getDateArray() {
        return this.dateArray;
    }

    /**
     * @return healthCheckAaggregatValueArray
     */
    public java.util.List<String> getHealthCheckAaggregatValueArray() {
        return this.healthCheckAaggregatValueArray;
    }

    /**
     * @return healthCheckDealedCount
     */
    public Integer getHealthCheckDealedCount() {
        return this.healthCheckDealedCount;
    }

    /**
     * @return healthCheckValueArray
     */
    public java.util.List<String> getHealthCheckValueArray() {
        return this.healthCheckValueArray;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return securityEventDealedCount
     */
    public Integer getSecurityEventDealedCount() {
        return this.securityEventDealedCount;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return suspEventAaggregatValueArray
     */
    public java.util.List<String> getSuspEventAaggregatValueArray() {
        return this.suspEventAaggregatValueArray;
    }

    /**
     * @return suspEventValueArray
     */
    public java.util.List<String> getSuspEventValueArray() {
        return this.suspEventValueArray;
    }

    /**
     * @return vulAaggregatValueArray
     */
    public java.util.List<String> getVulAaggregatValueArray() {
        return this.vulAaggregatValueArray;
    }

    /**
     * @return vulValueArray
     */
    public java.util.List<String> getVulValueArray() {
        return this.vulValueArray;
    }

    /**
     * @return vulnerabilityDealedCount
     */
    public Integer getVulnerabilityDealedCount() {
        return this.vulnerabilityDealedCount;
    }

    public static final class Builder {
        private java.util.List<String> dateArray; 
        private java.util.List<String> healthCheckAaggregatValueArray; 
        private Integer healthCheckDealedCount; 
        private java.util.List<String> healthCheckValueArray; 
        private String requestId; 
        private Integer securityEventDealedCount; 
        private Boolean success; 
        private java.util.List<String> suspEventAaggregatValueArray; 
        private java.util.List<String> suspEventValueArray; 
        private java.util.List<String> vulAaggregatValueArray; 
        private java.util.List<String> vulValueArray; 
        private Integer vulnerabilityDealedCount; 

        private Builder() {
        } 

        private Builder(DescribeOperateInfoResponseBody model) {
            this.dateArray = model.dateArray;
            this.healthCheckAaggregatValueArray = model.healthCheckAaggregatValueArray;
            this.healthCheckDealedCount = model.healthCheckDealedCount;
            this.healthCheckValueArray = model.healthCheckValueArray;
            this.requestId = model.requestId;
            this.securityEventDealedCount = model.securityEventDealedCount;
            this.success = model.success;
            this.suspEventAaggregatValueArray = model.suspEventAaggregatValueArray;
            this.suspEventValueArray = model.suspEventValueArray;
            this.vulAaggregatValueArray = model.vulAaggregatValueArray;
            this.vulValueArray = model.vulValueArray;
            this.vulnerabilityDealedCount = model.vulnerabilityDealedCount;
        } 

        /**
         * <p>The list of statistical dates. By default, the statistical dates for the last 15 days, including the current day, are returned. The list is sorted in ascending order by date and corresponds to the array elements in each ValueArray and AaggregatValueArray by position.</p>
         */
        public Builder dateArray(java.util.List<String> dateArray) {
            this.dateArray = dateArray;
            return this;
        }

        /**
         * <p>The list of cumulative numbers of health check risk items handled up to each statistical date. The list is accumulated daily in ascending order by statistical date and corresponds to the elements in DateArray by position.</p>
         */
        public Builder healthCheckAaggregatValueArray(java.util.List<String> healthCheckAaggregatValueArray) {
            this.healthCheckAaggregatValueArray = healthCheckAaggregatValueArray;
            return this;
        }

        /**
         * <p>The total number of health check risk items that have been handled in the last 15 days, including the current day.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder healthCheckDealedCount(Integer healthCheckDealedCount) {
            this.healthCheckDealedCount = healthCheckDealedCount;
            return this;
        }

        /**
         * <p>The list of the numbers of health check risk items handled each day. The list is sorted in ascending order by statistical date and corresponds to the elements in DateArray by position.</p>
         */
        public Builder healthCheckValueArray(java.util.List<String> healthCheckValueArray) {
            this.healthCheckValueArray = healthCheckValueArray;
            return this;
        }

        /**
         * <p>The ID of the request. This ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot issues.</p>
         * 
         * <strong>example:</strong>
         * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of security alerts that have been handled in the last 15 days, including the current day.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder securityEventDealedCount(Integer securityEventDealedCount) {
            this.securityEventDealedCount = securityEventDealedCount;
            return this;
        }

        /**
         * <p>Indicates whether the API call was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: The API call was successful.</li>
         * <li><strong>false</strong>: The API call failed.</li>
         * </ul>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The list of cumulative numbers of security alerts handled up to each statistical date. The list is accumulated daily in ascending order by statistical date and corresponds to the elements in DateArray by position.</p>
         */
        public Builder suspEventAaggregatValueArray(java.util.List<String> suspEventAaggregatValueArray) {
            this.suspEventAaggregatValueArray = suspEventAaggregatValueArray;
            return this;
        }

        /**
         * <p>The list of the numbers of security alerts handled each day. The list is sorted in ascending order by statistical date and corresponds to the elements in DateArray by position.</p>
         */
        public Builder suspEventValueArray(java.util.List<String> suspEventValueArray) {
            this.suspEventValueArray = suspEventValueArray;
            return this;
        }

        /**
         * <p>The list of cumulative numbers of vulnerabilities handled up to each statistical date. The list is accumulated daily in ascending order by statistical date and corresponds to the elements in DateArray by position.</p>
         */
        public Builder vulAaggregatValueArray(java.util.List<String> vulAaggregatValueArray) {
            this.vulAaggregatValueArray = vulAaggregatValueArray;
            return this;
        }

        /**
         * <p>The list of the numbers of vulnerabilities handled each day. The list is sorted in ascending order by statistical date and corresponds to the elements in DateArray by position.</p>
         */
        public Builder vulValueArray(java.util.List<String> vulValueArray) {
            this.vulValueArray = vulValueArray;
            return this;
        }

        /**
         * <p>The total number of vulnerabilities that have been handled in the last 15 days, including the current day.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder vulnerabilityDealedCount(Integer vulnerabilityDealedCount) {
            this.vulnerabilityDealedCount = vulnerabilityDealedCount;
            return this;
        }

        public DescribeOperateInfoResponseBody build() {
            return new DescribeOperateInfoResponseBody(this);
        } 

    } 

}
