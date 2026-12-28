// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link GetSyntheticFileUploadURLResponseBody} extends {@link TeaModel}
 *
 * <p>GetSyntheticFileUploadURLResponseBody</p>
 */
public class GetSyntheticFileUploadURLResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("FileName")
    private String fileName;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("UploadURL")
    private String uploadURL;

    private GetSyntheticFileUploadURLResponseBody(Builder builder) {
        this.fileName = builder.fileName;
        this.requestId = builder.requestId;
        this.uploadURL = builder.uploadURL;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSyntheticFileUploadURLResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fileName
     */
    public String getFileName() {
        return this.fileName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return uploadURL
     */
    public String getUploadURL() {
        return this.uploadURL;
    }

    public static final class Builder {
        private String fileName; 
        private String requestId; 
        private String uploadURL; 

        private Builder() {
        } 

        private Builder(GetSyntheticFileUploadURLResponseBody model) {
            this.fileName = model.fileName;
            this.requestId = model.requestId;
            this.uploadURL = model.uploadURL;
        } 

        /**
         * <p>The file name corresponding to the upload URL. If a non-empty file name is provided, the server removes the extension and appends a UUID and a millisecond timestamp to generate this name.</p>
         * 
         * <strong>example:</strong>
         * <p>root-ca_6fb87420-8de3-46c7-9a62-578adf053c11_1767225600000</p>
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>F327B14E-7C6D-4912-A8F4-E9A12A7B5C63</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The OSS pre-signed URL used to upload the file. The URL is valid for 900 seconds. Use the <code>PUT</code> method to upload the file and set <code>Content-Type</code> to <code>application/x-www-form-urlencoded</code>. The example omits signature parameters. Use the complete temporary URL returned by the API operation for actual uploads.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/uploads/root-ca_6fb87420-8de3-46c7-9a62-578adf053c11_1767225600000">https://example.com/uploads/root-ca_6fb87420-8de3-46c7-9a62-578adf053c11_1767225600000</a></p>
         */
        public Builder uploadURL(String uploadURL) {
            this.uploadURL = uploadURL;
            return this;
        }

        public GetSyntheticFileUploadURLResponseBody build() {
            return new GetSyntheticFileUploadURLResponseBody(this);
        } 

    } 

}
