// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link ListAlertEventsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertEventsResponseBody</p>
 */
public class ListAlertEventsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AlertEvents")
    private java.util.List<AlertEvents> alertEvents;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListAlertEventsResponseBody(Builder builder) {
        this.alertEvents = builder.alertEvents;
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertEventsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return alertEvents
     */
    public java.util.List<AlertEvents> getAlertEvents() {
        return this.alertEvents;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<AlertEvents> alertEvents; 
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAlertEventsResponseBody model) {
            this.alertEvents = model.alertEvents;
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The information about the alert events.</p>
         */
        public Builder alertEvents(java.util.List<AlertEvents> alertEvents) {
            this.alertEvents = alertEvents;
            return this;
        }

        /**
         * <p>The status code. A status code of 200 indicates that the request was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number of the gateway list.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page in the gateway list.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>395B1136-982E-4F95-BDCE-7323FFEF499E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call was successful.</p>
         * <ul>
         * <li>true: The call was successful.</li>
         * <li>false: The call failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of alert events.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAlertEventsResponseBody build() {
            return new ListAlertEventsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAlertEventsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertEventsResponseBody</p>
     */
    public static class AlertEvents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountId")
        private Long accountId;

        @com.aliyun.core.annotation.NameInMap("Display")
        private Boolean display;

        @com.aliyun.core.annotation.NameInMap("FirstTriggerTimestamp")
        private Long firstTriggerTimestamp;

        @com.aliyun.core.annotation.NameInMap("GatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("GatewayStatus")
        private String gatewayStatus;

        @com.aliyun.core.annotation.NameInMap("LastTriggerTimestamp")
        private Long lastTriggerTimestamp;

        @com.aliyun.core.annotation.NameInMap("Level")
        private String level;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("ShareIndexId")
        private String shareIndexId;

        @com.aliyun.core.annotation.NameInMap("ShareStatus")
        private String shareStatus;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StorageBundleId")
        private String storageBundleId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private AlertEvents(Builder builder) {
            this.accountId = builder.accountId;
            this.display = builder.display;
            this.firstTriggerTimestamp = builder.firstTriggerTimestamp;
            this.gatewayId = builder.gatewayId;
            this.gatewayStatus = builder.gatewayStatus;
            this.lastTriggerTimestamp = builder.lastTriggerTimestamp;
            this.level = builder.level;
            this.regionId = builder.regionId;
            this.shareIndexId = builder.shareIndexId;
            this.shareStatus = builder.shareStatus;
            this.status = builder.status;
            this.storageBundleId = builder.storageBundleId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AlertEvents create() {
            return builder().build();
        }

        /**
         * @return accountId
         */
        public Long getAccountId() {
            return this.accountId;
        }

        /**
         * @return display
         */
        public Boolean getDisplay() {
            return this.display;
        }

        /**
         * @return firstTriggerTimestamp
         */
        public Long getFirstTriggerTimestamp() {
            return this.firstTriggerTimestamp;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return gatewayStatus
         */
        public String getGatewayStatus() {
            return this.gatewayStatus;
        }

        /**
         * @return lastTriggerTimestamp
         */
        public Long getLastTriggerTimestamp() {
            return this.lastTriggerTimestamp;
        }

        /**
         * @return level
         */
        public String getLevel() {
            return this.level;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return shareIndexId
         */
        public String getShareIndexId() {
            return this.shareIndexId;
        }

        /**
         * @return shareStatus
         */
        public String getShareStatus() {
            return this.shareStatus;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return storageBundleId
         */
        public String getStorageBundleId() {
            return this.storageBundleId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Long accountId; 
            private Boolean display; 
            private Long firstTriggerTimestamp; 
            private String gatewayId; 
            private String gatewayStatus; 
            private Long lastTriggerTimestamp; 
            private String level; 
            private String regionId; 
            private String shareIndexId; 
            private String shareStatus; 
            private String status; 
            private String storageBundleId; 
            private String type; 

            private Builder() {
            } 

            private Builder(AlertEvents model) {
                this.accountId = model.accountId;
                this.display = model.display;
                this.firstTriggerTimestamp = model.firstTriggerTimestamp;
                this.gatewayId = model.gatewayId;
                this.gatewayStatus = model.gatewayStatus;
                this.lastTriggerTimestamp = model.lastTriggerTimestamp;
                this.level = model.level;
                this.regionId = model.regionId;
                this.shareIndexId = model.shareIndexId;
                this.shareStatus = model.shareStatus;
                this.status = model.status;
                this.storageBundleId = model.storageBundleId;
                this.type = model.type;
            } 

            /**
             * <p><strong>[Deprecated]</strong></p>
             * 
             * <strong>example:</strong>
             * <p>”“</p>
             */
            public Builder accountId(Long accountId) {
                this.accountId = accountId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong></p>
             * 
             * <strong>example:</strong>
             * <p>”“</p>
             */
            public Builder display(Boolean display) {
                this.display = display;
                return this;
            }

            /**
             * <p>The time when the alert was first triggered.</p>
             * 
             * <strong>example:</strong>
             * <p>1761559501337</p>
             */
            public Builder firstTriggerTimestamp(Long firstTriggerTimestamp) {
                this.firstTriggerTimestamp = firstTriggerTimestamp;
                return this;
            }

            /**
             * <p>The gateway ID.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-000dx594q3j5o663s8nx</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong></p>
             * 
             * <strong>example:</strong>
             * <p>”“</p>
             */
            public Builder gatewayStatus(String gatewayStatus) {
                this.gatewayStatus = gatewayStatus;
                return this;
            }

            /**
             * <p>The time when the alert was last triggered.</p>
             * 
             * <strong>example:</strong>
             * <p>1761570323090</p>
             */
            public Builder lastTriggerTimestamp(Long lastTriggerTimestamp) {
                this.lastTriggerTimestamp = lastTriggerTimestamp;
                return this;
            }

            /**
             * <p>The alert level. Valid value: warn.</p>
             * 
             * <strong>example:</strong>
             * <p>warn</p>
             */
            public Builder level(String level) {
                this.level = level;
                return this;
            }

            /**
             * <p>The region ID of the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-shanghai</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The share index ID.</p>
             * 
             * <strong>example:</strong>
             * <p>NFSnfs_share</p>
             */
            public Builder shareIndexId(String shareIndexId) {
                this.shareIndexId = shareIndexId;
                return this;
            }

            /**
             * <p><strong>[Deprecated]</strong></p>
             * 
             * <strong>example:</strong>
             * <p>”“</p>
             */
            public Builder shareStatus(String shareStatus) {
                this.shareStatus = shareStatus;
                return this;
            }

            /**
             * <p>The status of the alert event. Valid values:</p>
             * <ul>
             * <li>alerting: The alert is active.</li>
             * <li>restored: Restored to normal.</li>
             * <li>gatewayDeleted: The gateway is deleted.</li>
             * <li>shareDeleted: The share is deleted.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>alerting</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The gateway cluster ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sb-000iymnht76bdwsho0lm</p>
             */
            public Builder storageBundleId(String storageBundleId) {
                this.storageBundleId = storageBundleId;
                return this;
            }

            /**
             * <p>The alerting type. Valid values:</p>
             * <ul>
             * <li>throttling: Throttling.</li>
             * <li>uploadQueueFull: The upload queue is full.</li>
             * <li>lowMetaSpace: Insufficient metadata space.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>uploadQueueFull</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public AlertEvents build() {
                return new AlertEvents(this);
            } 

        } 

    }
}
