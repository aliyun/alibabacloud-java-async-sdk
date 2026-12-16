// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GenerateRdGlobalOnceTaskRequest} extends {@link RequestModel}
 *
 * <p>GenerateRdGlobalOnceTaskRequest</p>
 */
public class GenerateRdGlobalOnceTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Param")
    @com.aliyun.core.annotation.Validation(required = true)
    private String param;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskType;

    private GenerateRdGlobalOnceTaskRequest(Builder builder) {
        super(builder);
        this.param = builder.param;
        this.taskName = builder.taskName;
        this.taskType = builder.taskType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateRdGlobalOnceTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return param
     */
    public String getParam() {
        return this.param;
    }

    /**
     * @return taskName
     */
    public String getTaskName() {
        return this.taskName;
    }

    /**
     * @return taskType
     */
    public String getTaskType() {
        return this.taskType;
    }

    public static final class Builder extends Request.Builder<GenerateRdGlobalOnceTaskRequest, Builder> {
        private String param; 
        private String taskName; 
        private String taskType; 

        private Builder() {
            super();
        } 

        private Builder(GenerateRdGlobalOnceTaskRequest request) {
            super(request);
            this.param = request.param;
            this.taskName = request.taskName;
            this.taskType = request.taskType;
        } 

        /**
         * <p>The task parameters. This parameter is required. Specify a JSON string that is passed through as the context. The keys vary based on the TaskName parameter. If TaskName is set to <strong>RefreshAssets</strong>, the key is AssetType, which specifies the asset type. Valid values of AssetType: ecs, cloud_product, container_image, and cloud_k8s. Default value: ecs. If TaskName is set to <strong>CreateOrUpdateAssetGroup</strong>, the keys are GroupName and Uuids. If TaskName is set to <strong>DeleteGroup</strong>, the key is GroupName. If TaskName is set to <strong>ModifyAssetImportant</strong>, the keys are UuidList and ImportantCode. If TaskName is set to <strong>ModifyTagWithUuid</strong>, the keys are TagList, TagId, Target, UuidList, and MachineTypes. If TaskName is set to <strong>DeleteTagWithUuid</strong>, the keys are TagName and UuidList. If TaskName is set to <strong>ModifyPushAllTask</strong>, the keys are Tasks and Uuids. If TaskName is set to other values, the keys are taskType, taskName, source, and param. If taskType is empty, the parameter is discarded. The semantics of each key are the same as those of the parameters with the same names in public API operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AssetType&quot;:&quot;ecs&quot;}</p>
         */
        public Builder param(String param) {
            this.putQueryParameter("Param", param);
            this.param = param;
            return this;
        }

        /**
         * <p>The node name. This parameter is required. The node is dispatched to member accounts and executed based on this name. Valid values: <strong>RefreshAssets</strong> (asset synchronization), <strong>CreateOrUpdateAssetGroup</strong> (creates or updates an asset group), <strong>DeleteGroup</strong> (deletes a group), <strong>ModifyAssetImportant</strong> (modifies the importance level of an asset), <strong>ModifyTagWithUuid</strong> (modifies an asset label), <strong>DeleteTagWithUuid</strong> (deletes an asset label), and <strong>ModifyPushAllTask</strong> (dispatches a plugin node). If you specify other values, the pass-through branch is used. In this case, the Param parameter must be a JSON string that contains taskType, taskName, source, and param. The request is then forwarded as a one-time node to the member accounts.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RefreshAssets</p>
         */
        public Builder taskName(String taskName) {
            this.putQueryParameter("TaskName", taskName);
            this.taskName = taskName;
            return this;
        }

        /**
         * <p>The task type. This parameter is required. Only <strong>RESOURCE_DIRECTORY_JOB</strong> is supported, which specifies a global task for a resource directory. If you specify other values, the IllegalParam error is returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RESOURCE_DIRECTORY_JOB</p>
         */
        public Builder taskType(String taskType) {
            this.putQueryParameter("TaskType", taskType);
            this.taskType = taskType;
            return this;
        }

        @Override
        public GenerateRdGlobalOnceTaskRequest build() {
            return new GenerateRdGlobalOnceTaskRequest(this);
        } 

    } 

}
