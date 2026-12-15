// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sysom20231230.models;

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
 * {@link CreateVmcoreDiagnosisTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateVmcoreDiagnosisTaskRequest</p>
 */
public class CreateVmcoreDiagnosisTaskRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("debuginfoCommonUrl")
    private String debuginfoCommonUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("debuginfoUrl")
    private String debuginfoUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dmesgUrl")
    private String dmesgUrl;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("vmcoreUrl")
    private String vmcoreUrl;

    private CreateVmcoreDiagnosisTaskRequest(Builder builder) {
        super(builder);
        this.debuginfoCommonUrl = builder.debuginfoCommonUrl;
        this.debuginfoUrl = builder.debuginfoUrl;
        this.dmesgUrl = builder.dmesgUrl;
        this.taskType = builder.taskType;
        this.vmcoreUrl = builder.vmcoreUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateVmcoreDiagnosisTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return debuginfoCommonUrl
     */
    public String getDebuginfoCommonUrl() {
        return this.debuginfoCommonUrl;
    }

    /**
     * @return debuginfoUrl
     */
    public String getDebuginfoUrl() {
        return this.debuginfoUrl;
    }

    /**
     * @return dmesgUrl
     */
    public String getDmesgUrl() {
        return this.dmesgUrl;
    }

    /**
     * @return taskType
     */
    public String getTaskType() {
        return this.taskType;
    }

    /**
     * @return vmcoreUrl
     */
    public String getVmcoreUrl() {
        return this.vmcoreUrl;
    }

    public static final class Builder extends Request.Builder<CreateVmcoreDiagnosisTaskRequest, Builder> {
        private String debuginfoCommonUrl; 
        private String debuginfoUrl; 
        private String dmesgUrl; 
        private String taskType; 
        private String vmcoreUrl; 

        private Builder() {
            super();
        } 

        private Builder(CreateVmcoreDiagnosisTaskRequest request) {
            super(request);
            this.debuginfoCommonUrl = request.debuginfoCommonUrl;
            this.debuginfoUrl = request.debuginfoUrl;
            this.dmesgUrl = request.dmesgUrl;
            this.taskType = request.taskType;
            this.vmcoreUrl = request.vmcoreUrl;
        } 

        /**
         * <p>The download URL of the debuginfo-common file. This parameter is optional when the diagnostic type is vmcore. For CentOS or Alinux kernel diagnostics, the corresponding debuginfo-common file is automatically downloaded, and you do not need to provide this parameter. For other Linux distributions, you must manually provide the download URL of the debuginfo-common file that matches the Milvus version.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/debuginfo-common/file/path">https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/debuginfo-common/file/path</a></p>
         */
        public Builder debuginfoCommonUrl(String debuginfoCommonUrl) {
            this.putBodyParameter("debuginfoCommonUrl", debuginfoCommonUrl);
            this.debuginfoCommonUrl = debuginfoCommonUrl;
            return this;
        }

        /**
         * <p>The download URL of the debuginfo file or the vmcore file. This parameter is optional when the diagnosis type is vmcore.</p>
         * <p>For CentOS or Alinux kernel diagnostics, the system automatically downloads the corresponding debuginfo file, and you do not need to specify this parameter. For other Linux distributions, you must manually provide the download URL of the debuginfo file that matches the kernel version.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/debuginfo/file/path">https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/debuginfo/file/path</a></p>
         */
        public Builder debuginfoUrl(String debuginfoUrl) {
            this.putBodyParameter("debuginfoUrl", debuginfoUrl);
            this.debuginfoUrl = debuginfoUrl;
            return this;
        }

        /**
         * <p>The download URL of the dmesg log file. This parameter is required when the diagnostic type is dmesg.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/dmesg/file/path">https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/dmesg/file/path</a></p>
         */
        public Builder dmesgUrl(String dmesgUrl) {
            this.putBodyParameter("dmesgUrl", dmesgUrl);
            this.dmesgUrl = dmesgUrl;
            return this;
        }

        /**
         * <p>The task type. Valid values:</p>
         * <ul>
         * <li>vmcore: vmcore file diagnostic task</li>
         * <li>dmesg: dmesg log diagnostic task</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vmcore</p>
         */
        public Builder taskType(String taskType) {
            this.putBodyParameter("taskType", taskType);
            this.taskType = taskType;
            return this;
        }

        /**
         * <p>The download URL of the vmcore file. This parameter is required when the diagnostic type is vmcore.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/vmcore/file/path">https://bucket-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/vmcore/file/path</a></p>
         */
        public Builder vmcoreUrl(String vmcoreUrl) {
            this.putBodyParameter("vmcoreUrl", vmcoreUrl);
            this.vmcoreUrl = vmcoreUrl;
            return this;
        }

        @Override
        public CreateVmcoreDiagnosisTaskRequest build() {
            return new CreateVmcoreDiagnosisTaskRequest(this);
        } 

    } 

}
