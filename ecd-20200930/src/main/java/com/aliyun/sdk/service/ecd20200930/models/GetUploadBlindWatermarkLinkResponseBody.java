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
 * {@link GetUploadBlindWatermarkLinkResponseBody} extends {@link TeaModel}
 *
 * <p>GetUploadBlindWatermarkLinkResponseBody</p>
 */
public class GetUploadBlindWatermarkLinkResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("OssSignedUrl")
    private String ossSignedUrl;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetUploadBlindWatermarkLinkResponseBody(Builder builder) {
        this.ossSignedUrl = builder.ossSignedUrl;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetUploadBlindWatermarkLinkResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ossSignedUrl
     */
    public String getOssSignedUrl() {
        return this.ossSignedUrl;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String ossSignedUrl; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetUploadBlindWatermarkLinkResponseBody model) {
            this.ossSignedUrl = model.ossSignedUrl;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The signed Object Storage Service (OSS) URL used to upload the file.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://examplebucket.oss-cn-hangzhou.aliyuncs.com/watermark-demo.png?OSSAccessKeyId=LTAI****&Expires=1893456000&Signature=">https://examplebucket.oss-cn-hangzhou.aliyuncs.com/watermark-demo.png?OSSAccessKeyId=LTAI****&amp;Expires=1893456000&amp;Signature=</a>****</p>
         */
        public Builder ossSignedUrl(String ossSignedUrl) {
            this.ossSignedUrl = ossSignedUrl;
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

        public GetUploadBlindWatermarkLinkResponseBody build() {
            return new GetUploadBlindWatermarkLinkResponseBody(this);
        } 

    } 

}
