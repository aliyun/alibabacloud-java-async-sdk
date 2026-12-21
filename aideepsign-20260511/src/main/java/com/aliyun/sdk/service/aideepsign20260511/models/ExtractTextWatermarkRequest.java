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
 * {@link ExtractTextWatermarkRequest} extends {@link RequestModel}
 *
 * <p>ExtractTextWatermarkRequest</p>
 */
public class ExtractTextWatermarkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FromStart")
    private Boolean fromStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Subkey")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String subkey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Text")
    @com.aliyun.core.annotation.Validation(required = true)
    private String text;

    private ExtractTextWatermarkRequest(Builder builder) {
        super(builder);
        this.fromStart = builder.fromStart;
        this.subkey = builder.subkey;
        this.text = builder.text;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExtractTextWatermarkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fromStart
     */
    public Boolean getFromStart() {
        return this.fromStart;
    }

    /**
     * @return subkey
     */
    public String getSubkey() {
        return this.subkey;
    }

    /**
     * @return text
     */
    public String getText() {
        return this.text;
    }

    public static final class Builder extends Request.Builder<ExtractTextWatermarkRequest, Builder> {
        private Boolean fromStart; 
        private String subkey; 
        private String text; 

        private Builder() {
            super();
        } 

        private Builder(ExtractTextWatermarkRequest request) {
            super(request);
            this.fromStart = request.fromStart;
            this.subkey = request.subkey;
            this.text = request.text;
        } 

        /**
         * <p>Specifies whether to start scanning from the beginning of the text.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder fromStart(Boolean fromStart) {
            this.putQueryParameter("FromStart", fromStart);
            this.fromStart = fromStart;
            return this;
        }

        /**
         * <p>The optional custom key. The key must be 4 to 128 characters in length and can contain letters, digits, and hyphens (-). Underscores are not allowed. If this parameter is not specified, the server automatically assigns a key based on the tenant. The same key must be used for embedding and extraction to detect the watermark.</p>
         * 
         * <strong>example:</strong>
         * <p>my-team-key-01</p>
         */
        public Builder subkey(String subkey) {
            this.putQueryParameter("Subkey", subkey);
            this.subkey = subkey;
            return this;
        }

        /**
         * <p>The Base64-encoded UTF-8 text to check. The maximum size is 260 KiB based on the decoded raw UTF-8 byte count.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5paH5q2j...</p>
         */
        public Builder text(String text) {
            this.putQueryParameter("Text", text);
            this.text = text;
            return this;
        }

        @Override
        public ExtractTextWatermarkRequest build() {
            return new ExtractTextWatermarkRequest(this);
        } 

    } 

}
