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
 * {@link GetLoopieArtifactDownloadUrlResponseBody} extends {@link TeaModel}
 *
 * <p>GetLoopieArtifactDownloadUrlResponseBody</p>
 */
public class GetLoopieArtifactDownloadUrlResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("expire")
    private Long expire;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("url")
    private String url;

    private GetLoopieArtifactDownloadUrlResponseBody(Builder builder) {
        this.expire = builder.expire;
        this.requestId = builder.requestId;
        this.url = builder.url;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetLoopieArtifactDownloadUrlResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return expire
     */
    public Long getExpire() {
        return this.expire;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    public static final class Builder {
        private Long expire; 
        private String requestId; 
        private String url; 

        private Builder() {
        } 

        private Builder(GetLoopieArtifactDownloadUrlResponseBody model) {
            this.expire = model.expire;
            this.requestId = model.requestId;
            this.url = model.url;
        } 

        /**
         * <p>The expiration time of the download URL. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796115900</p>
         */
        public Builder expire(Long expire) {
            this.expire = expire;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The signed temporary download URL. Use the URL within its validity period and keep it secure to prevent leakage.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-beijing.aliyuncs.com/threads/thread-abc123/report.md?Expires=1796115900&Signature=">https://example-bucket.oss-cn-beijing.aliyuncs.com/threads/thread-abc123/report.md?Expires=1796115900&amp;Signature=</a>****</p>
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        public GetLoopieArtifactDownloadUrlResponseBody build() {
            return new GetLoopieArtifactDownloadUrlResponseBody(this);
        } 

    } 

}
