// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link GetBizConditionRequest} extends {@link RequestModel}
 *
 * <p>GetBizConditionRequest</p>
 */
public class GetBizConditionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Env")
    private String env;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QueryDraft")
    private Boolean queryDraft;

    private GetBizConditionRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.env = builder.env;
        this.id = builder.id;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
        this.queryDraft = builder.queryDraft;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetBizConditionRequest create() {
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
     * @return env
     */
    public String getEnv() {
        return this.env;
    }

    /**
     * @return id
     */
    public Long getId() {
        return this.id;
    }

    /**
     * @return opTenantId
     */
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    /**
     * @return opUserId
     */
    public String getOpUserId() {
        return this.opUserId;
    }

    /**
     * @return projectId
     */
    public Long getProjectId() {
        return this.projectId;
    }

    /**
     * @return queryDraft
     */
    public Boolean getQueryDraft() {
        return this.queryDraft;
    }

    public static final class Builder extends Request.Builder<GetBizConditionRequest, Builder> {
        private String regionId; 
        private String env; 
        private Long id; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 
        private Boolean queryDraft; 

        private Builder() {
            super();
        } 

        private Builder(GetBizConditionRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.env = request.env;
            this.id = request.id;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
            this.queryDraft = request.queryDraft;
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
         * <p>The query environment. For a dual-environment project, set this parameter to DEV to query the development environment or PROD to query the production environment. For a basic project, only PROD is supported. If this parameter is omitted, the default value is PROD.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        public Builder env(String env) {
            this.putQueryParameter("Env", env);
            this.env = env;
            return this;
        }

        /**
         * <p>Required. The ID of the business filter. You can set this parameter to the value of Data.Data[].Id returned by ListBizCondition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223535</p>
         */
        public Builder id(Long id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The tenant ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opTenantId(Long opTenantId) {
            this.putQueryParameter("OpTenantId", opTenantId);
            this.opTenantId = opTenantId;
            return this;
        }

        /**
         * <p>The ID of the operator.</p>
         * 
         * <strong>example:</strong>
         * <p>30001011</p>
         */
        public Builder opUserId(String opUserId) {
            this.putQueryParameter("OpUserId", opUserId);
            this.opUserId = opUserId;
            return this;
        }

        /**
         * <p>Required. The ID of the project to which the target object belongs. Make sure that the project and environment are the same as those used when you obtained the object.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        public Builder projectId(Long projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>Specifies whether to query the draft. Set this parameter to true to query the current working version. Use this value for objects that are created but not submitted. If this parameter is omitted or set to false, the submitted version in the selected environment is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder queryDraft(Boolean queryDraft) {
            this.putQueryParameter("QueryDraft", queryDraft);
            this.queryDraft = queryDraft;
            return this;
        }

        @Override
        public GetBizConditionRequest build() {
            return new GetBizConditionRequest(this);
        } 

    } 

}
