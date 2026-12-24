// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link BrandKnowledgeUpload} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeUpload</p>
 */
public class BrandKnowledgeUpload extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DocumentId")
    private String documentId;

    @com.aliyun.core.annotation.NameInMap("ExpiresAt")
    private Long expiresAt;

    @com.aliyun.core.annotation.NameInMap("FormFields")
    private java.util.Map<String, String> formFields;

    @com.aliyun.core.annotation.NameInMap("Headers")
    private java.util.Map<String, String> headers;

    @com.aliyun.core.annotation.NameInMap("Method")
    private String method;

    @com.aliyun.core.annotation.NameInMap("UploadUrl")
    private String uploadUrl;

    private BrandKnowledgeUpload(Builder builder) {
        this.documentId = builder.documentId;
        this.expiresAt = builder.expiresAt;
        this.formFields = builder.formFields;
        this.headers = builder.headers;
        this.method = builder.method;
        this.uploadUrl = builder.uploadUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeUpload create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return documentId
     */
    public String getDocumentId() {
        return this.documentId;
    }

    /**
     * @return expiresAt
     */
    public Long getExpiresAt() {
        return this.expiresAt;
    }

    /**
     * @return formFields
     */
    public java.util.Map<String, String> getFormFields() {
        return this.formFields;
    }

    /**
     * @return headers
     */
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    /**
     * @return method
     */
    public String getMethod() {
        return this.method;
    }

    /**
     * @return uploadUrl
     */
    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public static final class Builder {
        private String documentId; 
        private Long expiresAt; 
        private java.util.Map<String, String> formFields; 
        private java.util.Map<String, String> headers; 
        private String method; 
        private String uploadUrl; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeUpload model) {
            this.documentId = model.documentId;
            this.expiresAt = model.expiresAt;
            this.formFields = model.formFields;
            this.headers = model.headers;
            this.method = model.method;
            this.uploadUrl = model.uploadUrl;
        } 

        /**
         * DocumentId.
         */
        public Builder documentId(String documentId) {
            this.documentId = documentId;
            return this;
        }

        /**
         * ExpiresAt.
         */
        public Builder expiresAt(Long expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * FormFields.
         */
        public Builder formFields(java.util.Map<String, String> formFields) {
            this.formFields = formFields;
            return this;
        }

        /**
         * Headers.
         */
        public Builder headers(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }

        /**
         * Method.
         */
        public Builder method(String method) {
            this.method = method;
            return this;
        }

        /**
         * UploadUrl.
         */
        public Builder uploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
            return this;
        }

        public BrandKnowledgeUpload build() {
            return new BrandKnowledgeUpload(this);
        } 

    } 

}
