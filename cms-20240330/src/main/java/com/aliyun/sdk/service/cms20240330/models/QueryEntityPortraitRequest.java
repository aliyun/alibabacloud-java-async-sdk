// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link QueryEntityPortraitRequest} extends {@link RequestModel}
 *
 * <p>QueryEntityPortraitRequest</p>
 */
public class QueryEntityPortraitRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("entityType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityType;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("entityId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dimension")
    private String dimension;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("lookbackDays")
    @com.aliyun.core.annotation.Validation(maximum = 3650, minimum = 1)
    private Integer lookbackDays;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("needRawEvidence")
    private Boolean needRawEvidence;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("strictTimeFilter")
    private Boolean strictTimeFilter;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("symptom")
    @com.aliyun.core.annotation.Validation(required = true)
    private String symptom;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tokenBudget")
    @com.aliyun.core.annotation.Validation(maximum = 8192, minimum = 100)
    private Integer tokenBudget;

    private QueryEntityPortraitRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.entityType = builder.entityType;
        this.entityId = builder.entityId;
        this.dimension = builder.dimension;
        this.lookbackDays = builder.lookbackDays;
        this.needRawEvidence = builder.needRawEvidence;
        this.strictTimeFilter = builder.strictTimeFilter;
        this.symptom = builder.symptom;
        this.tokenBudget = builder.tokenBudget;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryEntityPortraitRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return entityType
     */
    public String getEntityType() {
        return this.entityType;
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return dimension
     */
    public String getDimension() {
        return this.dimension;
    }

    /**
     * @return lookbackDays
     */
    public Integer getLookbackDays() {
        return this.lookbackDays;
    }

    /**
     * @return needRawEvidence
     */
    public Boolean getNeedRawEvidence() {
        return this.needRawEvidence;
    }

    /**
     * @return strictTimeFilter
     */
    public Boolean getStrictTimeFilter() {
        return this.strictTimeFilter;
    }

    /**
     * @return symptom
     */
    public String getSymptom() {
        return this.symptom;
    }

    /**
     * @return tokenBudget
     */
    public Integer getTokenBudget() {
        return this.tokenBudget;
    }

    public static final class Builder extends Request.Builder<QueryEntityPortraitRequest, Builder> {
        private String workspace; 
        private String entityType; 
        private String entityId; 
        private String dimension; 
        private Integer lookbackDays; 
        private Boolean needRawEvidence; 
        private Boolean strictTimeFilter; 
        private String symptom; 
        private Integer tokenBudget; 

        private Builder() {
            super();
        } 

        private Builder(QueryEntityPortraitRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.entityType = request.entityType;
            this.entityId = request.entityId;
            this.dimension = request.dimension;
            this.lookbackDays = request.lookbackDays;
            this.needRawEvidence = request.needRawEvidence;
            this.strictTimeFilter = request.strictTimeFilter;
            this.symptom = request.symptom;
            this.tokenBudget = request.tokenBudget;
        } 

        /**
         * <p>The workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The entity type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ack.cluster</p>
         */
        public Builder entityType(String entityType) {
            this.putPathParameter("entityType", entityType);
            this.entityType = entityType;
            return this;
        }

        /**
         * <p>The entity ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c1a2b3c4d5e6f7890</p>
         */
        public Builder entityId(String entityId) {
            this.putPathParameter("entityId", entityId);
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>Restricts retrieval to a single cognitive dimension. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        public Builder dimension(String dimension) {
            this.putBodyParameter("dimension", dimension);
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The number of days to look back. Default value: 90.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        public Builder lookbackDays(Integer lookbackDays) {
            this.putBodyParameter("lookbackDays", lookbackDays);
            this.lookbackDays = lookbackDays;
            return this;
        }

        /**
         * <p>Specifies whether to return raw evidence chunks.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder needRawEvidence(Boolean needRawEvidence) {
            this.putBodyParameter("needRawEvidence", needRawEvidence);
            this.needRawEvidence = needRawEvidence;
            return this;
        }

        /**
         * <p>Specifies whether to truncate results by time. If set to true, results are truncated by time. By default, results are only weighted by time sorting.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder strictTimeFilter(Boolean strictTimeFilter) {
            this.putBodyParameter("strictTimeFilter", strictTimeFilter);
            this.strictTimeFilter = strictTimeFilter;
            return this;
        }

        /**
         * <p>The observed anomaly or issue to investigate.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Pods remain in the Pending state after the node pool is elastically scaled out</p>
         */
        public Builder symptom(String symptom) {
            this.putBodyParameter("symptom", symptom);
            this.symptom = symptom;
            return this;
        }

        /**
         * <p>The token budget for the evidence text. Default value: 1500.</p>
         * 
         * <strong>example:</strong>
         * <p>1500</p>
         */
        public Builder tokenBudget(Integer tokenBudget) {
            this.putBodyParameter("tokenBudget", tokenBudget);
            this.tokenBudget = tokenBudget;
            return this;
        }

        @Override
        public QueryEntityPortraitRequest build() {
            return new QueryEntityPortraitRequest(this);
        } 

    } 

}
