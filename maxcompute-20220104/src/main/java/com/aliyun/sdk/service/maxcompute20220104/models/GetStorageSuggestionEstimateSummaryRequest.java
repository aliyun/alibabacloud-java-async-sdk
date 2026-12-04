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
 * {@link GetStorageSuggestionEstimateSummaryRequest} extends {@link RequestModel}
 *
 * <p>GetStorageSuggestionEstimateSummaryRequest</p>
 */
public class GetStorageSuggestionEstimateSummaryRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dayToLongTerm")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer dayToLongTerm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dayToLowFrequency")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer dayToLowFrequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private GetStorageSuggestionEstimateSummaryRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.dayToLongTerm = builder.dayToLongTerm;
        this.dayToLowFrequency = builder.dayToLowFrequency;
        this.region = builder.region;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSuggestionEstimateSummaryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return dayToLongTerm
     */
    public Integer getDayToLongTerm() {
        return this.dayToLongTerm;
    }

    /**
     * @return dayToLowFrequency
     */
    public Integer getDayToLowFrequency() {
        return this.dayToLowFrequency;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<GetStorageSuggestionEstimateSummaryRequest, Builder> {
        private String project; 
        private Integer dayToLongTerm; 
        private Integer dayToLowFrequency; 
        private String region; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(GetStorageSuggestionEstimateSummaryRequest request) {
            super(request);
            this.project = request.project;
            this.dayToLongTerm = request.dayToLongTerm;
            this.dayToLowFrequency = request.dayToLowFrequency;
            this.region = request.region;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The number of days of inactivity before data is transitioned to long-term storage. A value of -1 indicates that this rule is disabled. At least one rule must be enabled for estimation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        public Builder dayToLongTerm(Integer dayToLongTerm) {
            this.putQueryParameter("dayToLongTerm", dayToLongTerm);
            this.dayToLongTerm = dayToLongTerm;
            return this;
        }

        /**
         * <p>The number of days of inactivity before data is transitioned to infrequent access storage. A value of -1 indicates that this rule is disabled. If both rules are enabled, the long-term threshold must be greater than the infrequent access threshold.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder dayToLowFrequency(Integer dayToLowFrequency) {
            this.putQueryParameter("dayToLowFrequency", dayToLowFrequency);
            this.dayToLowFrequency = dayToLowFrequency;
            return this;
        }

        /**
         * <p>The MaxCompute region ID. If omitted, the region in the request context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The MaxCompute tenant ID. If omitted, the tenant in the request context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        @Override
        public GetStorageSuggestionEstimateSummaryRequest build() {
            return new GetStorageSuggestionEstimateSummaryRequest(this);
        } 

    } 

}
