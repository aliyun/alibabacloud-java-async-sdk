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
 * {@link DescribeUserOssPathResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeUserOssPathResponseBody</p>
 */
public class DescribeUserOssPathResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OssPath")
    private String ossPath;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeUserOssPathResponseBody(Builder builder) {
        this.ossPath = builder.ossPath;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeUserOssPathResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ossPath
     */
    public String getOssPath() {
        return this.ossPath;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String ossPath; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeUserOssPathResponseBody model) {
            this.ossPath = model.ossPath;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The OSS path associated with the current user by Elastic Desktop Service.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket</p>
         */
        public Builder ossPath(String ossPath) {
            this.ossPath = ossPath;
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

        public DescribeUserOssPathResponseBody build() {
            return new DescribeUserOssPathResponseBody(this);
        } 

    } 

}
