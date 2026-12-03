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
 * {@link CreateComputeQuotaPlanRequest} extends {@link RequestModel}
 *
 * <p>CreateComputeQuotaPlanRequest</p>
 */
public class CreateComputeQuotaPlanRequest extends Request {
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

    private CreateComputeQuotaPlanRequest(Builder builder) {
        super(builder);
        this.nickname = builder.nickname;
        this.name = builder.name;
        this.quota = builder.quota;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateComputeQuotaPlanRequest create() {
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

    public static final class Builder extends Request.Builder<CreateComputeQuotaPlanRequest, Builder> {
        private String nickname; 
        private String name; 
        private Quota quota; 

        private Builder() {
            super();
        } 

        private Builder(CreateComputeQuotaPlanRequest request) {
            super(request);
            this.nickname = request.nickname;
            this.name = request.name;
            this.quota = request.quota;
        } 

        /**
         * <p>The nickname of the compute level-1 quota for which you want to create a plan.</p>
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
         * <p>The name of the new plan. The name must be unique among all plans under the same level-1 quota.</p>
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
         * <p>The level-1 quota configuration corresponding to the plan. The parameter field is used to specify the elastic reserved CUs for the level-1 quota.</p>
         */
        public Builder quota(Quota quota) {
            this.putBodyParameter("quota", quota);
            this.quota = quota;
            return this;
        }

        @Override
        public CreateComputeQuotaPlanRequest build() {
            return new CreateComputeQuotaPlanRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>CreateComputeQuotaPlanRequest</p>
     */
    public static class Parameter extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("elasticReservedCU")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long elasticReservedCU;

        private Parameter(Builder builder) {
            this.elasticReservedCU = builder.elasticReservedCU;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Parameter create() {
            return builder().build();
        }

        /**
         * @return elasticReservedCU
         */
        public Long getElasticReservedCU() {
            return this.elasticReservedCU;
        }

        public static final class Builder {
            private Long elasticReservedCU; 

            private Builder() {
            } 

            private Builder(Parameter model) {
                this.elasticReservedCU = model.elasticReservedCU;
            } 

            /**
             * <p>The elastic reserved CU value.</p>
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
     * {@link CreateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>CreateComputeQuotaPlanRequest</p>
     */
    public static class SubQuotaInfoListParameter extends TeaModel {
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
            private Long elasticReservedCU; 
            private Long maxCU; 
            private Long minCU; 

            private Builder() {
            } 

            private Builder(SubQuotaInfoListParameter model) {
                this.elasticReservedCU = model.elasticReservedCU;
                this.maxCU = model.maxCU;
                this.minCU = model.minCU;
            } 

            /**
             * <p>The elastic reserved CU value.</p>
             * <blockquote>
             * <ul>
             * <li>The sum of elasticReservedCU for all level-2 quotas cannot exceed the elasticReservedCU of the level-1 quota.</li>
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
             * <li>The maxCU of a level-2 quota cannot exceed the maxCU of the level-1 quota.</li>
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
             * <li>The minCU of a level-2 quota cannot exceed its own maxCU.</li>
             * <li>The sum of minCU for all level-2 quotas cannot exceed the minCU of the level-1 quota.</li>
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
     * {@link CreateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>CreateComputeQuotaPlanRequest</p>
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
             * <p>The nickname of the existing level-2 quota. This nickname is used to match the configuration. No new level-2 quotas are created when the plan is created.</p>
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
             * <p>The CU configuration for the level-2 quota.</p>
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
     * {@link CreateComputeQuotaPlanRequest} extends {@link TeaModel}
     *
     * <p>CreateComputeQuotaPlanRequest</p>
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
             * <p>The elastic reserved CU value for the level-1 quota.</p>
             */
            public Builder parameter(Parameter parameter) {
                this.parameter = parameter;
                return this;
            }

            /**
             * <p>The complete list of CU configurations for existing level-2 quotas in this plan. The nicknames and the number of level-2 quotas must match the current list under the level-1 quota.</p>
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
