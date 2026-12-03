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
 * {@link UpdateComputeQuotaPlanRequest} extends {@link RequestModel}
 *
 * <p>UpdateComputeQuotaPlanRequest</p>
 */
public class UpdateComputeQuotaPlanRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("nickname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nickname;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("quota")
    private Quota quota;

    private UpdateComputeQuotaPlanRequest(Builder builder) {
        super(builder);
        this.nickname = builder.nickname;
        this.name = builder.name;
        this.quota = builder.quota;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateComputeQuotaPlanRequest create() {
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
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return quota
     */
    public Quota getQuota() {
        return this.quota;
    }

    public static final class Builder extends Request.Builder<UpdateComputeQuotaPlanRequest, Builder> {
        private String nickname; 
        private String name; 
        private Quota quota; 

        private Builder() {
            super();
        } 

        private Builder(UpdateComputeQuotaPlanRequest request) {
            super(request);
            this.nickname = request.nickname;
            this.name = request.name;
            this.quota = request.quota;
        } 

        /**
         * <p>The nickname of the level-1 quota.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>os_ComputeQuota_p</p>
         */
        public Builder nickname(String nickname) {
            this.putPathParameter("nickname", nickname);
            this.nickname = nickname;
            return this;
        }

        /**
         * <p>The name of the quota plan.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>planA</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The quota properties.</p>
         */
        public Builder quota(Quota quota) {
            this.putBodyParameter("quota", quota);
            this.quota = quota;
            return this;
        }

        @Override
        public UpdateComputeQuotaPlanRequest build() {
            return new UpdateComputeQuotaPlanRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>UpdateComputeQuotaPlanRequest</p>
     */
    public static class Parameter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoScaleCPULimit")
        private Long autoScaleCPULimit;

        @com.aliyun.core.annotation.NameInMap("elasticReservedCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long elasticReservedCU;

        private Parameter(Builder builder) {
            this.autoScaleCPULimit = builder.autoScaleCPULimit;
            this.elasticReservedCU = builder.elasticReservedCU;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameter create() {
            return builder().build();
        }

        /**
         * @return autoScaleCPULimit
         */
        public Long getAutoScaleCPULimit() {
            return this.autoScaleCPULimit;
        }

        /**
         * @return elasticReservedCU
         */
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
        }

        public static final class Builder {
            private Long autoScaleCPULimit; 
            private Long elasticReservedCU; 

            private Builder() {
            } 

            private Builder(Parameter model) {
                this.autoScaleCPULimit = model.autoScaleCPULimit;
                this.elasticReservedCU = model.elasticReservedCU;
            } 

            /**
             * <p>The auto-scaling upper limit for general-purpose CPU computing of the level-1 quota, in CUs. The value must be a non-negative integer and cannot exceed the maxCU of the level-1 quota. A value of 0 indicates that auto-scaling is disabled. If you do not specify this parameter when you call the UpdateComputeQuotaPlan operation, the original value of the plan is retained. The auto-scaling upper limit of a level-2 quota for general-purpose CPU computing cannot exceed this value. If the upper limit is not configured, it is treated as 0 during validation. If you change the level-1 upper limit to 0, you must also explicitly set the upper limit to 0 in the same request for all level-2 quotas for general-purpose CPU computing that originally had a positive upper limit.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder autoScaleCPULimit(Long autoScaleCPULimit) {
                this.autoScaleCPULimit = autoScaleCPULimit;
                return this;
            }

            /**
             * <p>The number of elastic reserved CUs for the level-1 quota.</p>
             * <blockquote>
             * <ul>
             * <li>The ElasticReservedCU of the level-1 quota must be a multiple of 50.</li>
             * <li>The ElasticReservedCU of the level-1 quota must be greater than or equal to 0.</li>
             * <li>The ElasticReservedCU of the level-1 quota must be less than or equal to the MaxCU of the level-1 quota.</li>
             * </ul>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder elasticReservedCU(Long elasticReservedCU) {
                this.elasticReservedCU = elasticReservedCU;
                return this;
            }

            public Parameter build() {
                return new Parameter(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>UpdateComputeQuotaPlanRequest</p>
     */
    public static class SubQuotaInfoListParameter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoScaleCPULimit")
        private Long autoScaleCPULimit;

        @com.aliyun.core.annotation.NameInMap("elasticReservedCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long elasticReservedCU;

        @com.aliyun.core.annotation.NameInMap("maxCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long maxCU;

        @com.aliyun.core.annotation.NameInMap("minCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long minCU;

        private SubQuotaInfoListParameter(Builder builder) {
            this.autoScaleCPULimit = builder.autoScaleCPULimit;
            this.elasticReservedCU = builder.elasticReservedCU;
            this.maxCU = builder.maxCU;
            this.minCU = builder.minCU;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubQuotaInfoListParameter create() {
            return builder().build();
        }

        /**
         * @return autoScaleCPULimit
         */
        public Long getAutoScaleCPULimit() {
            return this.autoScaleCPULimit;
        }

        /**
         * @return elasticReservedCU
         */
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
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

        public static final class Builder {
            private Long autoScaleCPULimit; 
            private Long elasticReservedCU; 
            private Long maxCU; 
            private Long minCU; 

            private Builder() {
            } 

            private Builder(SubQuotaInfoListParameter model) {
                this.autoScaleCPULimit = model.autoScaleCPULimit;
                this.elasticReservedCU = model.elasticReservedCU;
                this.maxCU = model.maxCU;
                this.minCU = model.minCU;
            } 

            /**
             * <p>The auto-scaling upper limit for general-purpose CPU computing of the level-2 quota, in CUs. The value must be a non-negative integer and cannot exceed the auto-scaling upper limit of the level-1 quota. A value of 0 indicates that auto-scaling is disabled. If you do not specify this parameter when you call the UpdateComputeQuotaPlan operation, the original value of the plan is retained. If the upper limit is not configured, it is treated as 0 during validation. Therefore, if the level-1 upper limit is 0 or not configured, the upper limit of the level-2 quota for general-purpose CPU computing cannot be a positive number.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder autoScaleCPULimit(Long autoScaleCPULimit) {
                this.autoScaleCPULimit = autoScaleCPULimit;
                return this;
            }

            /**
             * <p>The number of elastic reserved CUs.</p>
             * <blockquote>
             * <ul>
             * <li>The ElasticReservedCU of the level-2 quota must be greater than or equal to 0. </li>
             * <li>The sum of the ElasticReservedCU of all level-2 quotas must be equal to the ElasticReservedCU of the level-1 quota.</li>
             * </ul>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder elasticReservedCU(Long elasticReservedCU) {
                this.elasticReservedCU = elasticReservedCU;
                return this;
            }

            /**
             * <p>The upper limit of reserved CUs.</p>
             * <blockquote>
             * <ul>
             * <li>The maxCU of the level-2 quota cannot exceed the maxCU of the level-1 quota.</li>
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
             * <p>The guaranteed number of reserved CUs.</p>
             * <blockquote>
             * <ul>
             * <li>The sum of the minCU of all level-2 quotas must be equal to the minCU of the level-1 quota.</li>
             * <li>The minCU of the level-2 quota cannot exceed its own maxCU.</li>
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

            public SubQuotaInfoListParameter build() {
                return new SubQuotaInfoListParameter(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>UpdateComputeQuotaPlanRequest</p>
     */
    public static class SubQuotaInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("nickName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String nickName;

        @com.aliyun.core.annotation.NameInMap("parameter")
        private SubQuotaInfoListParameter parameter;

        private SubQuotaInfoList(Builder builder) {
            this.nickName = builder.nickName;
            this.parameter = builder.parameter;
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
        public SubQuotaInfoListParameter getParameter() {
            return this.parameter;
        }

        public static final class Builder {
            private String nickName; 
            private SubQuotaInfoListParameter parameter; 

            private Builder() {
            } 

            private Builder(SubQuotaInfoList model) {
                this.nickName = model.nickName;
                this.parameter = model.parameter;
            } 

            /**
             * <p>The nickname of the level-2 quota.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>os_ComputeQuota</p>
             */
            public Builder nickName(String nickName) {
                this.nickName = nickName;
                return this;
            }

            /**
             * <p>The properties of the level-2 quota.</p>
             */
            public Builder parameter(SubQuotaInfoListParameter parameter) {
                this.parameter = parameter;
                return this;
            }

            public SubQuotaInfoList build() {
                return new SubQuotaInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>UpdateComputeQuotaPlanRequest</p>
     */
    public static class Quota extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("parameter")
        private Parameter parameter;

        @com.aliyun.core.annotation.NameInMap("subQuotaInfoList")
        private java.util.List<SubQuotaInfoList> subQuotaInfoList;

        private Quota(Builder builder) {
            this.parameter = builder.parameter;
            this.subQuotaInfoList = builder.subQuotaInfoList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Quota create() {
            return builder().build();
        }

        /**
         * @return parameter
         */
        public Parameter getParameter() {
            return this.parameter;
        }

        /**
         * @return subQuotaInfoList
         */
        public java.util.List<SubQuotaInfoList> getSubQuotaInfoList() {
            return this.subQuotaInfoList;
        }

        public static final class Builder {
            private Parameter parameter; 
            private java.util.List<SubQuotaInfoList> subQuotaInfoList; 

            private Builder() {
            } 

            private Builder(Quota model) {
                this.parameter = model.parameter;
                this.subQuotaInfoList = model.subQuotaInfoList;
            } 

            /**
             * <p>The properties of the level-1 quota.</p>
             */
            public Builder parameter(Parameter parameter) {
                this.parameter = parameter;
                return this;
            }

            /**
             * <p>The list of level-2 quotas.</p>
             */
            public Builder subQuotaInfoList(java.util.List<SubQuotaInfoList> subQuotaInfoList) {
                this.subQuotaInfoList = subQuotaInfoList;
                return this;
            }

            public Quota build() {
                return new Quota(this);
            } 

        } 

    }
}
