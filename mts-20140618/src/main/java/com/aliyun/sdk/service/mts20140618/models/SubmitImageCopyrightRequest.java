// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link SubmitImageCopyrightRequest} extends {@link RequestModel}
 *
 * <p>SubmitImageCopyrightRequest</p>
 */
public class SubmitImageCopyrightRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Message")
    @com.aliyun.core.annotation.Validation(required = true)
    private String message;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Output")
    private String output;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private String params;

    private SubmitImageCopyrightRequest(Builder builder) {
        super(builder);
        this.message = builder.message;
        this.output = builder.output;
        this.params = builder.params;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitImageCopyrightRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return output
     */
    public String getOutput() {
        return this.output;
    }

    /**
     * @return params
     */
    public String getParams() {
        return this.params;
    }

    public static final class Builder extends Request.Builder<SubmitImageCopyrightRequest, Builder> {
        private String message; 
        private String output; 
        private String params; 

        private Builder() {
            super();
        } 

        private Builder(SubmitImageCopyrightRequest request) {
            super(request);
            this.message = request.message;
            this.output = request.output;
            this.params = request.params;
        } 

        /**
         * <p>The watermark information.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>T-Head Semiconductor</p>
         */
        public Builder message(String message) {
            this.putQueryParameter("Message", message);
            this.message = message;
            return this;
        }

        /**
         * <p>The OSS output path for the watermarked image.</p>
         * <blockquote>
         * <p>The region of the OSS bucket must be the same as the region of MPS.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Bucket&quot;:&quot;abc-test&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;out.jpeg&quot;}</p>
         */
        public Builder output(String output) {
            this.putQueryParameter("Output", output);
            this.output = output;
            return this;
        }

        /**
         * <p>The watermark parameters. Metric description:</p>
         * <ul>
         * <li>width: the width of the output image.</li>
         * <li>height: the height of the output image.</li>
         * <li>afa: the transparent value of the watermark image. Valid values: 0 to 255.</li>
         * <li>type: the watermark type. Valid values: 0 (Algorithm 0, applicable to game rendering) and 1 (Algorithm 1, applicable to general app rendering).</li>
         * <li>version: the watermark version. Only 0 is supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;width&quot;:2999, &quot;height&quot;:2999, &quot;afa&quot;: 3, &quot;type&quot;:1, &quot;version&quot;:0}</p>
         */
        public Builder params(String params) {
            this.putQueryParameter("Params", params);
            this.params = params;
            return this;
        }

        @Override
        public SubmitImageCopyrightRequest build() {
            return new SubmitImageCopyrightRequest(this);
        } 

    } 

}
