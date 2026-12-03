// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link UpdateComputeSubQuotaRequest} extends {@link RequestModel}
 *
 * <p>UpdateComputeSubQuotaRequest</p>
 */
public class UpdateComputeSubQuotaRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("nickname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nickname;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("subQuotaInfoList")
    private java.util.List<SubQuotaInfoList> subQuotaInfoList;

    private UpdateComputeSubQuotaRequest(Builder builder) {
        super(builder);
        this.nickname = builder.nickname;
        this.subQuotaInfoList = builder.subQuotaInfoList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateComputeSubQuotaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return nickname
     */
    public String getNickname() {
        return this.nickname;
    }

    /**
     * @return subQuotaInfoList
     */
    public java.util.List<SubQuotaInfoList> getSubQuotaInfoList() {
        return this.subQuotaInfoList;
    }

    public static final class Builder extends Request.Builder<UpdateComputeSubQuotaRequest, Builder> {
        private String nickname; 
        private java.util.List<SubQuotaInfoList> subQuotaInfoList; 

        private Builder() {
            super();
        } 

        private Builder(UpdateComputeSubQuotaRequest request) {
            super(request);
            this.nickname = request.nickname;
            this.subQuotaInfoList = request.subQuotaInfoList;
        } 

        /**
         * <p>The nickname of the compute primary quota. The nickname must end with _p.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_compute_p</p>
         */
        public Builder nickname(String nickname) {
            this.putPathParameter("nickname", nickname);
            this.nickname = nickname;
            return this;
        }

        /**
         * <p>The complete list of target secondary quotas. Each item must contain a unique nickName and the compute resource parameter. If you submit an empty list or omit this list, the system processes it as an empty target list.</p>
         */
        public Builder subQuotaInfoList(java.util.List<SubQuotaInfoList> subQuotaInfoList) {
            this.putBodyParameter("subQuotaInfoList", subQuotaInfoList);
            this.subQuotaInfoList = subQuotaInfoList;
            return this;
        }

        @Override
        public UpdateComputeSubQuotaRequest build() {
            return new UpdateComputeSubQuotaRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateComputeSubQuotaRequest} extends {@link TeaModel}
     *
     * <p>UpdateComputeSubQuotaRequest</p>
     */
    public static class Parameter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enablePriority")
        private Boolean enablePriority;

        @com.aliyun.core.annotation.NameInMap("forceReservedMin")
        private Boolean forceReservedMin;

        @com.aliyun.core.annotation.NameInMap("maxCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long maxCU;

        @com.aliyun.core.annotation.NameInMap("minCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long minCU;

        @com.aliyun.core.annotation.NameInMap("schedulerType")
        private String schedulerType;

        @com.aliyun.core.annotation.NameInMap("singleJobCULimit")
        private Long singleJobCULimit;

        private Parameter(Builder builder) {
            this.enablePriority = builder.enablePriority;
            this.forceReservedMin = builder.forceReservedMin;
            this.maxCU = builder.maxCU;
            this.minCU = builder.minCU;
            this.schedulerType = builder.schedulerType;
            this.singleJobCULimit = builder.singleJobCULimit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameter create() {
            return builder().build();
        }

        /**
         * @return enablePriority
         */
        public Boolean getEnablePriority() {
            return this.enablePriority;
        }

        /**
         * @return forceReservedMin
         */
        public Boolean getForceReservedMin() {
            return this.forceReservedMin;
        }

        /**
         * @return maxCU
         */
        public Long getMaxCU() {
            return this.maxCU;
        }

        /**
         * @return minCU
         */
        public Long getMinCU() {
            return this.minCU;
        }

        /**
         * @return schedulerType
         */
        public String getSchedulerType() {
            return this.schedulerType;
        }

        /**
         * @return singleJobCULimit
         */
        public Long getSingleJobCULimit() {
            return this.singleJobCULimit;
        }

        public static final class Builder {
            private Boolean enablePriority; 
            private Boolean forceReservedMin; 
            private Long maxCU; 
            private Long minCU; 
            private String schedulerType; 
            private Long singleJobCULimit; 

            private Builder() {
            } 

            private Builder(Parameter model) {
                this.enablePriority = model.enablePriority;
                this.forceReservedMin = model.forceReservedMin;
                this.maxCU = model.maxCU;
                this.minCU = model.minCU;
                this.schedulerType = model.schedulerType;
                this.singleJobCULimit = model.singleJobCULimit;
            } 

            /**
             * <p>Specifies whether to enable priority.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enablePriority(Boolean enablePriority) {
                this.enablePriority = enablePriority;
                return this;
            }

            /**
             * <p>Specifies whether the resources are exclusive.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder forceReservedMin(Boolean forceReservedMin) {
                this.forceReservedMin = forceReservedMin;
                return this;
            }

            /**
             * <p>The upper limit of reserved CUs.</p>
             * <blockquote>
             * <ul>
             * <li>The maxCU value of a secondary quota cannot exceed the maxCU value of the primary quota.</li>
             * </ul>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder maxCU(Long maxCU) {
                this.maxCU = maxCU;
                return this;
            }

            /**
             * <p>The guaranteed reserved CUs.</p>
             * <blockquote>
             * <ul>
             * <li>The minCU value of a secondary quota cannot exceed its own maxCU value.</li>
             * <li>The sum of minCU values of all secondary quotas cannot exceed the minCU value of the primary quota.</li>
             * </ul>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder minCU(Long minCU) {
                this.minCU = minCU;
                return this;
            }

            /**
             * <p>The scheduling policy.</p>
             * 
             * <strong>example:</strong>
             * <p>Fifo</p>
             */
            public Builder schedulerType(String schedulerType) {
                this.schedulerType = schedulerType;
                return this;
            }

            /**
             * <p>The CU limit for a single job.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder singleJobCULimit(Long singleJobCULimit) {
                this.singleJobCULimit = singleJobCULimit;
                return this;
            }

            public Parameter build() {
                return new Parameter(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateComputeSubQuotaRequest} extends {@link TeaModel}
     *
     * <p>UpdateComputeSubQuotaRequest</p>
     */
    public static class SubQuotaInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("nickName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String nickName;

        @com.aliyun.core.annotation.NameInMap("parameter")
        private Parameter parameter;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private SubQuotaInfoList(Builder builder) {
            this.nickName = builder.nickName;
            this.parameter = builder.parameter;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubQuotaInfoList create() {
            return builder().build();
        }

        /**
         * @return nickName
         */
        public String getNickName() {
            return this.nickName;
        }

        /**
         * @return parameter
         */
        public Parameter getParameter() {
            return this.parameter;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String nickName; 
            private Parameter parameter; 
            private String type; 

            private Builder() {
            } 

            private Builder(SubQuotaInfoList model) {
                this.nickName = model.nickName;
                this.parameter = model.parameter;
                this.type = model.type;
            } 

            /**
             * <p>The nickname of the secondary quota. Nicknames in the same request must be unique.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>example_compute_batch</p>
             */
            public Builder nickName(String nickName) {
                this.nickName = nickName;
                return this;
            }

            /**
             * <p>The compute resource configuration of the secondary quota. The value of minCU cannot be greater than the value of maxCU for the same secondary quota, and the sum of minCU values of all secondary quotas cannot exceed the minCU value of the primary quota.</p>
             */
            public Builder parameter(Parameter parameter) {
                this.parameter = parameter;
                return this;
            }

            /**
             * <p>The quota type.</p>
             * 
             * <strong>example:</strong>
             * <p>FUXI_OFFLINE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public SubQuotaInfoList build() {
                return new SubQuotaInfoList(this);
            } 

        } 

    }
}
