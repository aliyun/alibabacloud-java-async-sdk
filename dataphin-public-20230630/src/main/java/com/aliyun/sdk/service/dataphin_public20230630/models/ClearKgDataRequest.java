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
 * {@link ClearKgDataRequest} extends {@link RequestModel}
 *
 * <p>ClearKgDataRequest</p>
 */
public class ClearKgDataRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClearCommand")
    @com.aliyun.core.annotation.Validation(required = true)
    private ClearCommand clearCommand;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    private ClearKgDataRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.clearCommand = builder.clearCommand;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ClearKgDataRequest create() {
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
     * @return clearCommand
     */
    public ClearCommand getClearCommand() {
        return this.clearCommand;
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

    public static final class Builder extends Request.Builder<ClearKgDataRequest, Builder> {
        private String regionId; 
        private ClearCommand clearCommand; 
        private Long opTenantId; 
        private String opUserId; 

        private Builder() {
            super();
        } 

        private Builder(ClearKgDataRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.clearCommand = request.clearCommand;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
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
         * <p>The command to clear the knowledge graph data.</p>
         * <p>This parameter is required.</p>
         */
        public Builder clearCommand(ClearCommand clearCommand) {
            String clearCommandShrink = shrink(clearCommand, "ClearCommand", "json");
            this.putBodyParameter("ClearCommand", clearCommandShrink);
            this.clearCommand = clearCommand;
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

        @Override
        public ClearKgDataRequest build() {
            return new ClearKgDataRequest(this);
        } 

    } 

    /**
     * 
     * {@link ClearKgDataRequest} extends {@link TeaModel}
     *
     * <p>ClearKgDataRequest</p>
     */
    public static class ClearCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EntityTypeCodes")
        private java.util.List<String> entityTypeCodes;

        @com.aliyun.core.annotation.NameInMap("IsRetry")
        private Boolean isRetry;

        @com.aliyun.core.annotation.NameInMap("RelationTypeCodes")
        private java.util.List<String> relationTypeCodes;

        @com.aliyun.core.annotation.NameInMap("WorkspaceId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String workspaceId;

        private ClearCommand(Builder builder) {
            this.entityTypeCodes = builder.entityTypeCodes;
            this.isRetry = builder.isRetry;
            this.relationTypeCodes = builder.relationTypeCodes;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ClearCommand create() {
            return builder().build();
        }

        /**
         * @return entityTypeCodes
         */
        public java.util.List<String> getEntityTypeCodes() {
            return this.entityTypeCodes;
        }

        /**
         * @return isRetry
         */
        public Boolean getIsRetry() {
            return this.isRetry;
        }

        /**
         * @return relationTypeCodes
         */
        public java.util.List<String> getRelationTypeCodes() {
            return this.relationTypeCodes;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private java.util.List<String> entityTypeCodes; 
            private Boolean isRetry; 
            private java.util.List<String> relationTypeCodes; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(ClearCommand model) {
                this.entityTypeCodes = model.entityTypeCodes;
                this.isRetry = model.isRetry;
                this.relationTypeCodes = model.relationTypeCodes;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The selected entity type codes.</p>
             */
            public Builder entityTypeCodes(java.util.List<String> entityTypeCodes) {
                this.entityTypeCodes = entityTypeCodes;
                return this;
            }

            /**
             * <p>Specifies whether to resume the failed original tasks in the current workspace.</p>
             */
            public Builder isRetry(Boolean isRetry) {
                this.isRetry = isRetry;
                return this;
            }

            /**
             * <p>The selected relation type codes.</p>
             */
            public Builder relationTypeCodes(java.util.List<String> relationTypeCodes) {
                this.relationTypeCodes = relationTypeCodes;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>wk01</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public ClearCommand build() {
                return new ClearCommand(this);
            } 

        } 

    }
}
