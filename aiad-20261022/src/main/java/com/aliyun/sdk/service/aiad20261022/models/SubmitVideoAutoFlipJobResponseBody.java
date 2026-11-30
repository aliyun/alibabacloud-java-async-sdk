// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiad20261022.models;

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
 * {@link SubmitVideoAutoFlipJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitVideoAutoFlipJobResponseBody</p>
 */
public class SubmitVideoAutoFlipJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("JobId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private SubmitVideoAutoFlipJobResponseBody(Builder builder) {
        this.jobId = builder.jobId;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoAutoFlipJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String jobId; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(SubmitVideoAutoFlipJobResponseBody model) {
            this.jobId = model.jobId;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>已受理的任务 ID。返回 ID 不代表处理完成，请通过 Get/List 查询结果。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vaf_4e1aa349c07c417fa307a8d0792ea6ee</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>本次请求 ID，由平台生成并由后端回填。</p>
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>成功响应固定为 true</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public SubmitVideoAutoFlipJobResponseBody build() {
            return new SubmitVideoAutoFlipJobResponseBody(this);
        } 

    } 

}
