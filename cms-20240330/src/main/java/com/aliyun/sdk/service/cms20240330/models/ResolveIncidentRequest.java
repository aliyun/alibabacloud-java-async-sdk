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
 * {@link ResolveIncidentRequest} extends {@link RequestModel}
 *
 * <p>ResolveIncidentRequest</p>
 */
public class ResolveIncidentRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("uuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuid;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operatorContactId")
    private String operatorContactId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("operatorName")
    private String operatorName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("rootCauseCategory")
    private String rootCauseCategory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("solution")
    private String solution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ResolveIncidentRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.uuid = builder.uuid;
        this.operatorContactId = builder.operatorContactId;
        this.operatorName = builder.operatorName;
        this.rootCauseCategory = builder.rootCauseCategory;
        this.solution = builder.solution;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ResolveIncidentRequest create() {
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
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    /**
     * @return operatorContactId
     */
    public String getOperatorContactId() {
        return this.operatorContactId;
    }

    /**
     * @return operatorName
     */
    public String getOperatorName() {
        return this.operatorName;
    }

    /**
     * @return rootCauseCategory
     */
    public String getRootCauseCategory() {
        return this.rootCauseCategory;
    }

    /**
     * @return solution
     */
    public String getSolution() {
        return this.solution;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ResolveIncidentRequest, Builder> {
        private String regionId; 
        private String uuid; 
        private String operatorContactId; 
        private String operatorName; 
        private String rootCauseCategory; 
        private String solution; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ResolveIncidentRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.uuid = request.uuid;
            this.operatorContactId = request.operatorContactId;
            this.operatorName = request.operatorName;
            this.rootCauseCategory = request.rootCauseCategory;
            this.solution = request.solution;
            this.workspace = request.workspace;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The unique UUID of the incident.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-e5f6-7890-abcd-ef1234567890</p>
         */
        public Builder uuid(String uuid) {
            this.putPathParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        /**
         * <p>The contact ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>user-contact-001</p>
         */
        public Builder operatorContactId(String operatorContactId) {
            this.putBodyParameter("operatorContactId", operatorContactId);
            this.operatorContactId = operatorContactId;
            return this;
        }

        /**
         * <p>The name of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        public Builder operatorName(String operatorName) {
            this.putBodyParameter("operatorName", operatorName);
            this.operatorName = operatorName;
            return this;
        }

        /**
         * <p>The root cause category.</p>
         * 
         * <strong>example:</strong>
         * <p>CONFIGURATION_ERROR</p>
         */
        public Builder rootCauseCategory(String rootCauseCategory) {
            this.putBodyParameter("rootCauseCategory", rootCauseCategory);
            this.rootCauseCategory = rootCauseCategory;
            return this;
        }

        /**
         * <p>The description of the Solutions.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal operation restored after restarting the service</p>
         */
        public Builder solution(String solution) {
            this.putBodyParameter("solution", solution);
            this.solution = solution;
            return this;
        }

        /**
         * <p>The name of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-test</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ResolveIncidentRequest build() {
            return new ResolveIncidentRequest(this);
        } 

    } 

}
