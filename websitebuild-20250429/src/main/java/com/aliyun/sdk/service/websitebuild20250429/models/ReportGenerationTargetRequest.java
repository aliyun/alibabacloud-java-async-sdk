// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link ReportGenerationTargetRequest} extends {@link RequestModel}
 *
 * <p>ReportGenerationTargetRequest</p>
 */
public class ReportGenerationTargetRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String eventId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GenerationTarget")
    @com.aliyun.core.annotation.Validation(required = true)
    private String generationTarget;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProviderAppId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String providerAppId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProviderTaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String providerTaskId;

    private ReportGenerationTargetRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.eventId = builder.eventId;
        this.generationTarget = builder.generationTarget;
        this.providerAppId = builder.providerAppId;
        this.providerTaskId = builder.providerTaskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReportGenerationTargetRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return eventId
     */
    public String getEventId() {
        return this.eventId;
    }

    /**
     * @return generationTarget
     */
    public String getGenerationTarget() {
        return this.generationTarget;
    }

    /**
     * @return providerAppId
     */
    public String getProviderAppId() {
        return this.providerAppId;
    }

    /**
     * @return providerTaskId
     */
    public String getProviderTaskId() {
        return this.providerTaskId;
    }

    public static final class Builder extends Request.Builder<ReportGenerationTargetRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String eventId; 
        private String generationTarget; 
        private String providerAppId; 
        private String providerTaskId; 

        private Builder() {
            super();
        } 

        private Builder(ReportGenerationTargetRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.eventId = request.eventId;
            this.generationTarget = request.generationTarget;
            this.providerAppId = request.providerAppId;
            this.providerTaskId = request.providerTaskId;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the business instance to which the generation task belongs. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261206090000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The event ID. It is used only for event association and can vary across different retries of the same task. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>event-20261206-001</p>
         */
        public Builder eventId(String eventId) {
            this.putQueryParameter("EventId", eventId);
            this.eventId = eventId;
            return this;
        }

        /**
         * <p>The target of the generation task. Required. Valid values: WXZ_1_0 and YUNQI_NATIVE.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>YUNQI_NATIVE</p>
         */
        public Builder generationTarget(String generationTarget) {
            this.putQueryParameter("GenerationTarget", generationTarget);
            this.generationTarget = generationTarget;
            return this;
        }

        /**
         * <p>The ID of the partner application bound to the business instance in the current environment. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>app-example-001</p>
         */
        public Builder providerAppId(String providerAppId) {
            this.putQueryParameter("ProviderAppId", providerAppId);
            this.providerAppId = providerAppId;
            return this;
        }

        /**
         * <p>The ID of the generation task in the partner application. Keep this value consistent during retries. Required. The value must be 1 to 96 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>generation-task-001</p>
         */
        public Builder providerTaskId(String providerTaskId) {
            this.putQueryParameter("ProviderTaskId", providerTaskId);
            this.providerTaskId = providerTaskId;
            return this;
        }

        @Override
        public ReportGenerationTargetRequest build() {
            return new ReportGenerationTargetRequest(this);
        } 

    } 

}
