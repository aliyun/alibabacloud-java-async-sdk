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
 * {@link SubmitTraceM3u8JobRequest} extends {@link RequestModel}
 *
 * <p>SubmitTraceM3u8JobRequest</p>
 */
public class SubmitTraceM3u8JobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KeyUri")
    private String keyUri;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Output")
    private String output;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private String params;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Trace")
    private String trace;

    private SubmitTraceM3u8JobRequest(Builder builder) {
        super(builder);
        this.keyUri = builder.keyUri;
        this.mediaId = builder.mediaId;
        this.output = builder.output;
        this.params = builder.params;
        this.trace = builder.trace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitTraceM3u8JobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return keyUri
     */
    public String getKeyUri() {
        return this.keyUri;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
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

    /**
     * @return trace
     */
    public String getTrace() {
        return this.trace;
    }

    public static final class Builder extends Request.Builder<SubmitTraceM3u8JobRequest, Builder> {
        private String keyUri; 
        private String mediaId; 
        private String output; 
        private String params; 
        private String trace; 

        private Builder() {
            super();
        } 

        private Builder(SubmitTraceM3u8JobRequest request) {
            super(request);
            this.keyUri = request.keyUri;
            this.mediaId = request.mediaId;
            this.output = request.output;
            this.params = request.params;
            this.trace = request.trace;
        } 

        /**
         * <p>The URI of the key server.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cipher.abc.com">https://cipher.abc.com</a></p>
         */
        public Builder keyUri(String keyUri) {
            this.putQueryParameter("KeyUri", keyUri);
            this.keyUri = keyUri;
            return this;
        }

        /**
         * <p>The media ID of the processed AB stream. You can obtain it from the response parameters of the operation for submitting a video tracing watermark AB stream.</p>
         * 
         * <strong>example:</strong>
         * <p>437bd2b516ffda105d07b12a9a82****</p>
         */
        public Builder mediaId(String mediaId) {
            this.putQueryParameter("MediaId", mediaId);
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>The OSS output URL for the M3U8 file.</p>
         * <blockquote>
         * <p>The region of the OSS bucket must be the same as the region of the current MPS service.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Bucket&quot;:&quot;exampleBucket&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;out.m3u8&quot;}</p>
         */
        public Builder output(String output) {
            this.putQueryParameter("Output", output);
            this.output = output;
            return this;
        }

        /**
         * <p>The watermark job parameters, in JSON string format. The following parameters are supported:</p>
         * <ul>
         * <li><p>m3u8Type: the algorithm type. Default value: v1.</p>
         * <ul>
         * <li><p>v1: generates an M3U8 file with absolute paths, which can be played directly. The signature authentication is valid for 24 hours. After it expires, you must resubmit the job to obtain the M3U8 file.</p>
         * </li>
         * <li><p>v2: generates an M3U8 file with relative paths, which must be placed in the same path as the TS files.</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;m3u8Type&quot;:&quot;v1&quot;}</p>
         */
        public Builder params(String params) {
            this.putQueryParameter("Params", params);
            this.params = params;
            return this;
        }

        /**
         * <p>The tracing watermark information.</p>
         * 
         * <strong>example:</strong>
         * <p>Today Monday</p>
         */
        public Builder trace(String trace) {
            this.putQueryParameter("Trace", trace);
            this.trace = trace;
            return this;
        }

        @Override
        public SubmitTraceM3u8JobRequest build() {
            return new SubmitTraceM3u8JobRequest(this);
        } 

    } 

}
