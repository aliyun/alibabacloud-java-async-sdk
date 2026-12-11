// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link GetSnapshotErrorFileDownloadLinkResponseBody} extends {@link TeaModel}
 *
 * <p>GetSnapshotErrorFileDownloadLinkResponseBody</p>
 */
public class GetSnapshotErrorFileDownloadLinkResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Url")
    private String url;

    private GetSnapshotErrorFileDownloadLinkResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.url = builder.url;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSnapshotErrorFileDownloadLinkResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private Boolean success; 
        private String url; 

        private Builder() {
        } 

        private Builder(GetSnapshotErrorFileDownloadLinkResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
            this.url = model.url;
        } 

        /**
         * <p>The return code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned message. The value is typically successful if the request is successful, or the corresponding error message if an error occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>473469C7-***-C83E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. Valid values:</p>
         * <ul>
         * <li>true: The request is successful.</li>
         * <li>false: The request failed.</li>
         * </ul>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The download URL of the error file. The URL is a signed temporary Object Storage Service (OSS) URL and is valid for 1 hour.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://a-hbr-temp-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/job-000***gb6_0.csv?Expires=1649406469&OSSAccessKeyId=LTAI************&Signature=26%2B***KU8%3D">https://a-hbr-temp-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/job-000***gb6_0.csv?Expires=1649406469&amp;OSSAccessKeyId=LTAI************&amp;Signature=26%2B***KU8%3D</a></p>
         */
        public Builder url(String url) {
            this.url = url;
            return this;
        }

        public GetSnapshotErrorFileDownloadLinkResponseBody build() {
            return new GetSnapshotErrorFileDownloadLinkResponseBody(this);
        } 

    } 

}
