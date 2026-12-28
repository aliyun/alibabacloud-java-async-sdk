// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeIntelligentGuardTaskInstanceResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeIntelligentGuardTaskInstanceResponseBody</p>
 */
public class DescribeIntelligentGuardTaskInstanceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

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

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    private DescribeIntelligentGuardTaskInstanceResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeIntelligentGuardTaskInstanceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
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
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String code; 
        private java.util.List<Data> data; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Boolean success; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(DescribeIntelligentGuardTaskInstanceResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.success = model.success;
            this.total = model.total;
        } 

        /**
         * <p>The business status code. The value is <code>200</code> if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The list of instances protected by the intelligent protection task returned on the current page. Each record contains the instance information and the task status for each protection type.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message returned by the API. The value is <code>success</code> if the query is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number returned in the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries returned per page in the current query. The instance IDs are deduplicated.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>a53b79dc-b3fd-4f70-825d-d4421038234b</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the query is successful. A value of <code>true</code> indicates success, and a value of <code>false</code> indicates failure.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of instances that meet the filter conditions. The instance IDs are deduplicated.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public DescribeIntelligentGuardTaskInstanceResponseBody build() {
            return new DescribeIntelligentGuardTaskInstanceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeIntelligentGuardTaskInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIntelligentGuardTaskInstanceResponseBody</p>
     */
    public static class GuardStatus extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GuardType")
        private String guardType;

        @com.aliyun.core.annotation.NameInMap("JobId")
        private String jobId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private GuardStatus(Builder builder) {
            this.guardType = builder.guardType;
            this.jobId = builder.jobId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GuardStatus create() {
            return builder().build();
        }

        /**
         * @return guardType
         */
        public String getGuardType() {
            return this.guardType;
        }

        /**
         * @return jobId
         */
        public String getJobId() {
            return this.jobId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String guardType; 
            private String jobId; 
            private String status; 

            private Builder() {
            } 

            private Builder(GuardStatus model) {
                this.guardType = model.guardType;
                this.jobId = model.jobId;
                this.status = model.status;
            } 

            /**
             * <p>The identifier of the protection type corresponding to the status record.</p>
             * 
             * <strong>example:</strong>
             * <p>NetOutRatePercentageRaise</p>
             */
            public Builder guardType(String guardType) {
                this.guardType = guardType;
                return this;
            }

            /**
             * <p>The ID of the downstream protection job corresponding to the protection type.</p>
             * 
             * <strong>example:</strong>
             * <p>123ab4c56d789e012f34ab567cdefa8b</p>
             */
            public Builder jobId(String jobId) {
                this.jobId = jobId;
                return this;
            }

            /**
             * <p>The task status of the protection type. A value of <code>running</code> indicates that the task is running, <code>stop</code> indicates that the task is stopped, and <code>fail</code> indicates that the task failed.</p>
             * 
             * <strong>example:</strong>
             * <p>running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public GuardStatus build() {
                return new GuardStatus(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeIntelligentGuardTaskInstanceResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeIntelligentGuardTaskInstanceResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("GuardStatus")
        private java.util.List<GuardStatus> guardStatus;

        @com.aliyun.core.annotation.NameInMap("Instance")
        private String instance;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("TaskId")
        private String taskId;

        private Data(Builder builder) {
            this.category = builder.category;
            this.description = builder.description;
            this.guardStatus = builder.guardStatus;
            this.instance = builder.instance;
            this.regionId = builder.regionId;
            this.taskId = builder.taskId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return guardStatus
         */
        public java.util.List<GuardStatus> getGuardStatus() {
            return this.guardStatus;
        }

        /**
         * @return instance
         */
        public String getInstance() {
            return this.instance;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return taskId
         */
        public String getTaskId() {
            return this.taskId;
        }

        public static final class Builder {
            private String category; 
            private String description; 
            private java.util.List<GuardStatus> guardStatus; 
            private String instance; 
            private String regionId; 
            private String taskId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.category = model.category;
                this.description = model.description;
                this.guardStatus = model.guardStatus;
                this.instance = model.instance;
                this.regionId = model.regionId;
                this.taskId = model.taskId;
            } 

            /**
             * <p>The category of the Alibaba Cloud service to which the instance belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>eip</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The description of the instance recorded when the instance is added to the intelligent protection task.</p>
             * 
             * <strong>example:</strong>
             * <p>Elastic IP address for the service entry point</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of protection statuses for the instance under the task. Each item corresponds to a protection type.</p>
             */
            public Builder guardStatus(java.util.List<GuardStatus> guardStatus) {
                this.guardStatus = guardStatus;
                return this;
            }

            /**
             * <p>The ID of the instance protected by the intelligent protection task.</p>
             * 
             * <strong>example:</strong>
             * <p>eip-bp1example00000000000</p>
             */
            public Builder instance(String instance) {
                this.instance = instance;
                return this;
            }

            /**
             * <p>The ID of the region where the instance resides.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The ID (UUID) of the intelligent protection task to which the instance belongs. You can use this value as the <code>TaskId</code> in a query request.</p>
             * 
             * <strong>example:</strong>
             * <p>2fdcdb67-1d4c-4182-b5fe-0c13bb870ec4</p>
             */
            public Builder taskId(String taskId) {
                this.taskId = taskId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
