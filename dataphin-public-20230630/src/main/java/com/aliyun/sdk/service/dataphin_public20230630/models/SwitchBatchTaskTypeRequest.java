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
 * {@link SwitchBatchTaskTypeRequest} extends {@link RequestModel}
 *
 * <p>SwitchBatchTaskTypeRequest</p>
 */
public class SwitchBatchTaskTypeRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpTenantId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long opTenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OpUserId")
    private String opUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SwitchCommand")
    private SwitchCommand switchCommand;

    private SwitchBatchTaskTypeRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.opTenantId = builder.opTenantId;
        this.opUserId = builder.opUserId;
        this.switchCommand = builder.switchCommand;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SwitchBatchTaskTypeRequest create() {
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
     * @return switchCommand
     */
    public SwitchCommand getSwitchCommand() {
        return this.switchCommand;
    }

    public static final class Builder extends Request.Builder<SwitchBatchTaskTypeRequest, Builder> {
        private String regionId; 
        private Long opTenantId; 
        private String opUserId; 
        private SwitchCommand switchCommand; 

        private Builder() {
            super();
        } 

        private Builder(SwitchBatchTaskTypeRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.opTenantId = request.opTenantId;
            this.opUserId = request.opUserId;
            this.switchCommand = request.switchCommand;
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
         * <p>The command to switch the offline task type.</p>
         */
        public Builder switchCommand(SwitchCommand switchCommand) {
            String switchCommandShrink = shrink(switchCommand, "SwitchCommand", "json");
            this.putBodyParameter("SwitchCommand", switchCommandShrink);
            this.switchCommand = switchCommand;
            return this;
        }

        @Override
        public SwitchBatchTaskTypeRequest build() {
            return new SwitchBatchTaskTypeRequest(this);
        } 

    } 

    /**
     * 
     * {@link SwitchBatchTaskTypeRequest} extends {@link TeaModel}
     *
     * <p>SwitchBatchTaskTypeRequest</p>
     */
    public static class SwitchCommand extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long fileId;

        @com.aliyun.core.annotation.NameInMap("ProjectId")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long projectId;

        @com.aliyun.core.annotation.NameInMap("TargetScheduleType")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer targetScheduleType;

        private SwitchCommand(Builder builder) {
            this.fileId = builder.fileId;
            this.projectId = builder.projectId;
            this.targetScheduleType = builder.targetScheduleType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SwitchCommand create() {
            return builder().build();
        }

        /**
         * @return fileId
         */
        public Long getFileId() {
            return this.fileId;
        }

        /**
         * @return projectId
         */
        public Long getProjectId() {
            return this.projectId;
        }

        /**
         * @return targetScheduleType
         */
        public Integer getTargetScheduleType() {
            return this.targetScheduleType;
        }

        public static final class Builder {
            private Long fileId; 
            private Long projectId; 
            private Integer targetScheduleType; 

            private Builder() {
            } 

            private Builder(SwitchCommand model) {
                this.fileId = model.fileId;
                this.projectId = model.projectId;
                this.targetScheduleType = model.targetScheduleType;
            } 

            /**
             * <p>The ID of the file in the folder tree to which the node belongs.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7176758077577280</p>
             */
            public Builder fileId(Long fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The project ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>7128268454335680</p>
             */
            public Builder projectId(Long projectId) {
                this.projectId = projectId;
                return this;
            }

            /**
             * <p>The target task type. Valid values:</p>
             * <ul>
             * <li>1: Scheduled task.</li>
             * <li>3: Manual task.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder targetScheduleType(Integer targetScheduleType) {
                this.targetScheduleType = targetScheduleType;
                return this;
            }

            public SwitchCommand build() {
                return new SwitchCommand(this);
            } 

        } 

    }
}
