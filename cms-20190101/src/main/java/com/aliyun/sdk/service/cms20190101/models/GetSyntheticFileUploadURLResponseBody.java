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
         * FileName.
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * UploadURL.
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
