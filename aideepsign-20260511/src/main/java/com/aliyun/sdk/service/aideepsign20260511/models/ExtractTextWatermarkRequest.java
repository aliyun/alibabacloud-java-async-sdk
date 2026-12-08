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
    @com.aliyun.core.annotation.NameInMap("IncludePoints")
    private Boolean includePoints;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Text")
    @com.aliyun.core.annotation.Validation(required = true)
    private String text;

    private ExtractTextWatermarkRequest(Builder builder) {
        super(builder);
        this.fromStart = builder.fromStart;
        this.includePoints = builder.includePoints;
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
     * @return includePoints
     */
    public Boolean getIncludePoints() {
        return this.includePoints;
    }

    /**
     * @return text
     */
    public String getText() {
        return this.text;
    }

    public static final class Builder extends Request.Builder<ExtractTextWatermarkRequest, Builder> {
        private Boolean fromStart; 
        private Boolean includePoints; 
        private String text; 

        private Builder() {
            super();
        } 

        private Builder(ExtractTextWatermarkRequest request) {
            super(request);
            this.fromStart = request.fromStart;
            this.includePoints = request.includePoints;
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
         * <p>Specifies whether to return the hit point details in PointsDetailJson.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includePoints(Boolean includePoints) {
            this.putQueryParameter("IncludePoints", includePoints);
            this.includePoints = includePoints;
            return this;
        }

        /**
         * <p>The Base64-encoded UTF-8 text to be detected. The size limit is 260 KiB based on the decoded raw UTF-8 byte count.</p>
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
