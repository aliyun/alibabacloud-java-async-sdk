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
 * {@link UpdateComputePayAsYouGoQuotaRequest} extends {@link RequestModel}
 *
 * <p>UpdateComputePayAsYouGoQuotaRequest</p>
 */
public class UpdateComputePayAsYouGoQuotaRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("nickname")
    @com.aliyun.core.annotation.Validation(required = true)
    private String nickname;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("enablePriority")
    private Boolean enablePriority;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("forceReservedMin")
    private Boolean forceReservedMin;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("schedulerType")
    private String schedulerType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("singleJobCULimit")
    private Long singleJobCULimit;

    private UpdateComputePayAsYouGoQuotaRequest(Builder builder) {
        super(builder);
        this.nickname = builder.nickname;
        this.enablePriority = builder.enablePriority;
        this.forceReservedMin = builder.forceReservedMin;
        this.schedulerType = builder.schedulerType;
        this.singleJobCULimit = builder.singleJobCULimit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateComputePayAsYouGoQuotaRequest create() {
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

    public static final class Builder extends Request.Builder<UpdateComputePayAsYouGoQuotaRequest, Builder> {
        private String nickname; 
        private Boolean enablePriority; 
        private Boolean forceReservedMin; 
        private String schedulerType; 
        private Long singleJobCULimit; 

        private Builder() {
            super();
        } 

        private Builder(UpdateComputePayAsYouGoQuotaRequest request) {
            super(request);
            this.nickname = request.nickname;
            this.enablePriority = request.enablePriority;
            this.forceReservedMin = request.forceReservedMin;
            this.schedulerType = request.schedulerType;
            this.singleJobCULimit = request.singleJobCULimit;
        } 

        /**
         * <p>The name of the pay-as-you-go compute quota.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_quota</p>
         */
        public Builder nickname(String nickname) {
            this.putPathParameter("nickname", nickname);
            this.putBodyParameter("nickname", nickname);
            this.nickname = nickname;
            return this;
        }

        /**
         * <p>Specifies whether to enable job priority scheduling. Valid values: true and false.</p>
         */
        public Builder enablePriority(Boolean enablePriority) {
            this.putBodyParameter("enablePriority", enablePriority);
            this.enablePriority = enablePriority;
            return this;
        }

        /**
         * <p>The parameters that can be modified for pay-as-you-go.</p>
         */
        public Builder forceReservedMin(Boolean forceReservedMin) {
            this.putBodyParameter("forceReservedMin", forceReservedMin);
            this.forceReservedMin = forceReservedMin;
            return this;
        }

        /**
         * <p>The scheduling policy. Valid values: Fifo (first-in, first-out) and Fair (fair scheduling).</p>
         * 
         * <strong>example:</strong>
         * <p>Fifo</p>
         */
        public Builder schedulerType(String schedulerType) {
            this.putBodyParameter("schedulerType", schedulerType);
            this.schedulerType = schedulerType;
            return this;
        }

        /**
         * <p>The maximum number of compute units (CUs) that a single job can use.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder singleJobCULimit(Long singleJobCULimit) {
            this.putBodyParameter("singleJobCULimit", singleJobCULimit);
            this.singleJobCULimit = singleJobCULimit;
            return this;
        }

        @Override
        public UpdateComputePayAsYouGoQuotaRequest build() {
            return new UpdateComputePayAsYouGoQuotaRequest(this);
        } 

    } 

}
