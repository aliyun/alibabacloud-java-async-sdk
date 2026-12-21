// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aideepsign20260511.models;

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
 * {@link EmbedTextWatermarkRequest} extends {@link RequestModel}
 *
 * <p>EmbedTextWatermarkRequest</p>
 */
public class EmbedTextWatermarkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    @com.aliyun.core.annotation.Validation(required = true)
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Subkey")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String subkey;

    private EmbedTextWatermarkRequest(Builder builder) {
        super(builder);
        this.content = builder.content;
        this.subkey = builder.subkey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EmbedTextWatermarkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return subkey
     */
    public String getSubkey() {
        return this.subkey;
    }

    public static final class Builder extends Request.Builder<EmbedTextWatermarkRequest, Builder> {
        private String content; 
        private String subkey; 

        private Builder() {
            super();
        } 

        private Builder(EmbedTextWatermarkRequest request) {
            super(request);
            this.content = request.content;
            this.subkey = request.subkey;
        } 

        /**
         * <p>The Base64-encoded UTF-8 text. The maximum size of the decoded raw UTF-8 bytes is 64 KiB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5paH5q2j...</p>
         */
        public Builder content(String content) {
            this.putQueryParameter("Content", content);
            this.content = content;
            return this;
        }

        /**
         * <p>The optional custom key, which must be 4 to 128 characters in length and can contain only letters, digits, and hyphens. Underscores are not allowed. If this parameter is not specified, the server automatically assigns a key based on the tenant. The same key must be used for embedding and extraction to ensure successful detection.</p>
         * 
         * <strong>example:</strong>
         * <p>my-team-key-01</p>
         */
        public Builder subkey(String subkey) {
            this.putQueryParameter("Subkey", subkey);
            this.subkey = subkey;
            return this;
        }

        @Override
        public EmbedTextWatermarkRequest build() {
            return new EmbedTextWatermarkRequest(this);
        } 

    } 

}
