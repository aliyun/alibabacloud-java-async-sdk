// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link UpdateOptimizationProjectResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateOptimizationProjectResponseBody</p>
 */
public class UpdateOptimizationProjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("project")
    private OptimizationProject project;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateOptimizationProjectResponseBody(Builder builder) {
        this.project = builder.project;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateOptimizationProjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public OptimizationProject getProject() {
        return this.project;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private OptimizationProject project; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(UpdateOptimizationProjectResponseBody model) {
            this.project = model.project;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the optimization project.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;projectName&quot;:&quot;dingtalk-qa&quot;,&quot;status&quot;:&quot;Active&quot;}</p>
         */
        public Builder project(OptimizationProject project) {
            this.project = project;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-3D4E-5F6A-7B8C9D0E1F2A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public UpdateOptimizationProjectResponseBody build() {
            return new UpdateOptimizationProjectResponseBody(this);
        } 

    } 

}
