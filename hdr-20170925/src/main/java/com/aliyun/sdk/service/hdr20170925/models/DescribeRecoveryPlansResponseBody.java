// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeRecoveryPlansResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRecoveryPlansResponseBody</p>
 */
public class DescribeRecoveryPlansResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RecoveryPlans")
    private RecoveryPlans recoveryPlans;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeRecoveryPlansResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.recoveryPlans = builder.recoveryPlans;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRecoveryPlansResponseBody create() {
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
     * @return recoveryPlans
     */
    public RecoveryPlans getRecoveryPlans() {
        return this.recoveryPlans;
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
        private String code; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private RecoveryPlans recoveryPlans; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeRecoveryPlansResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.recoveryPlans = model.recoveryPlans;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The response code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The current page number for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page for paging in a paged query. Maximum value: 100. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * RecoveryPlans.
         */
        public Builder recoveryPlans(RecoveryPlans recoveryPlans) {
            this.recoveryPlans = recoveryPlans;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>F2812CD7-03E7-5774-9EE5-827D8398A670</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of recovery plans.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeRecoveryPlansResponseBody build() {
            return new DescribeRecoveryPlansResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRecoveryPlansResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRecoveryPlansResponseBody</p>
     */
    public static class RecoveryPlan extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Direction")
        private String direction;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("RecoveryPlanId")
        private String recoveryPlanId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private RecoveryPlan(Builder builder) {
            this.direction = builder.direction;
            this.name = builder.name;
            this.recoveryPlanId = builder.recoveryPlanId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecoveryPlan create() {
            return builder().build();
        }

        /**
         * @return direction
         */
        public String getDirection() {
            return this.direction;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return recoveryPlanId
         */
        public String getRecoveryPlanId() {
            return this.recoveryPlanId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String direction; 
            private String name; 
            private String recoveryPlanId; 
            private String status; 

            private Builder() {
            } 

            private Builder(RecoveryPlan model) {
                this.direction = model.direction;
                this.name = model.name;
                this.recoveryPlanId = model.recoveryPlanId;
                this.status = model.status;
            } 

            /**
             * Direction.
             */
            public Builder direction(String direction) {
                this.direction = direction;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * RecoveryPlanId.
             */
            public Builder recoveryPlanId(String recoveryPlanId) {
                this.recoveryPlanId = recoveryPlanId;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public RecoveryPlan build() {
                return new RecoveryPlan(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeRecoveryPlansResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRecoveryPlansResponseBody</p>
     */
    public static class RecoveryPlans extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("recoveryPlan")
        private java.util.List<RecoveryPlan> recoveryPlan;

        private RecoveryPlans(Builder builder) {
            this.recoveryPlan = builder.recoveryPlan;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecoveryPlans create() {
            return builder().build();
        }

        /**
         * @return recoveryPlan
         */
        public java.util.List<RecoveryPlan> getRecoveryPlan() {
            return this.recoveryPlan;
        }

        public static final class Builder {
            private java.util.List<RecoveryPlan> recoveryPlan; 

            private Builder() {
            } 

            private Builder(RecoveryPlans model) {
                this.recoveryPlan = model.recoveryPlan;
            } 

            /**
             * recoveryPlan.
             */
            public Builder recoveryPlan(java.util.List<RecoveryPlan> recoveryPlan) {
                this.recoveryPlan = recoveryPlan;
                return this;
            }

            public RecoveryPlans build() {
                return new RecoveryPlans(this);
            } 

        } 

    }
}
