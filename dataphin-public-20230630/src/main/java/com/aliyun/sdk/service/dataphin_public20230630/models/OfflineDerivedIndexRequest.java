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
 * {@link OfflineDerivedIndexRequest} extends {@link RequestModel}
 *
 * <p>OfflineDerivedIndexRequest</p>
 */
public class OfflineDerivedIndexRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Command")
    @com.aliyun.core.annotation.Validation(required = true)
    private Command command;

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

    private OfflineDerivedIndexRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.command = builder.command;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OfflineDerivedIndexRequest create() {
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
     * @return command
     */
    public Command getCommand() {
        return this.command;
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

    public static final class Builder extends Request.Builder<OfflineDerivedIndexRequest, Builder> {
        private String regionId; 
        private Command command; 
        private Long opTenantId; 
        private String opUserId; 
        private Long projectId; 

        private Builder() {
            super();
        } 

        private Builder(OfflineDerivedIndexRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.command = request.command;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.projectId = request.projectId;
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
         * <p>The request command.</p>
         * <p>This parameter is required.</p>
         */
        public Builder command(Command command) {
            String commandShrink = shrink(command, "Command", "json");
            this.putBodyParameter("Command", commandShrink);
            this.command = command;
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
         * <p>The ID of the operation user.</p>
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
         * <p>Required. The positive integer ID of the target project. All derived metrics must belong to this project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to pass Env.</p>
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

        @Override
        public OfflineDerivedIndexRequest build() {
            return new OfflineDerivedIndexRequest(this);
        } 

    } 

    /**
     * 
     * {@link OfflineDerivedIndexRequest} extends {@link TeaModel}
     *
     * <p>OfflineDerivedIndexRequest</p>
     */
    public static class Command extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DerivedIndexIdList")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Long> derivedIndexIdList;

        @com.aliyun.core.annotation.NameInMap("OfflineComment")
        private String offlineComment;

        private Command(Builder builder) {
            this.derivedIndexIdList = builder.derivedIndexIdList;
            this.offlineComment = builder.offlineComment;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Command create() {
            return builder().build();
        }

        /**
         * @return derivedIndexIdList
         */
        public java.util.List<Long> getDerivedIndexIdList() {
            return this.derivedIndexIdList;
        }

        /**
         * @return offlineComment
         */
        public String getOfflineComment() {
            return this.offlineComment;
        }

        public static final class Builder {
            private java.util.List<Long> derivedIndexIdList; 
            private String offlineComment; 

            private Builder() {
            } 

            private Builder(Command model) {
                this.derivedIndexIdList = model.derivedIndexIdList;
                this.offlineComment = model.offlineComment;
            } 

            /**
             * <p>The list of derived metric IDs.</p>
             * <p>This parameter is required.</p>
             */
            public Builder derivedIndexIdList(java.util.List<Long> derivedIndexIdList) {
                this.derivedIndexIdList = derivedIndexIdList;
                return this;
            }

            /**
             * <p>Optional. The reason for taking offline or the change description. Up to 128 characters. An empty string is used when omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>Take derived metrics offline</p>
             */
            public Builder offlineComment(String offlineComment) {
                this.offlineComment = offlineComment;
                return this;
            }

            public Command build() {
                return new Command(this);
            } 

        } 

    }
}
