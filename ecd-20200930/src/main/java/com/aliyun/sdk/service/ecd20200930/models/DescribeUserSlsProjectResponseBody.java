// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link DescribeUserSlsProjectResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUserSlsProjectResponseBody</p>
 */
public class DescribeUserSlsProjectResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ProjectName")
    private java.util.List<String> projectName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeUserSlsProjectResponseBody(Builder builder) {
        this.projectName = builder.projectName;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUserSlsProjectResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public java.util.List<String> getProjectName() {
        return this.projectName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<String> projectName; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeUserSlsProjectResponseBody model) {
            this.projectName = model.projectName;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of Simple Log Service (SLS) project names that match the specified conditions.</p>
         */
        public Builder projectName(java.util.List<String> projectName) {
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeUserSlsProjectResponseBody build() {
            return new DescribeUserSlsProjectResponseBody(this);
        } 

    } 

}
