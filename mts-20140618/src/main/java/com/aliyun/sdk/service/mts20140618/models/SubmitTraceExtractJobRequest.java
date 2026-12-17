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
 * {@link SubmitTraceExtractJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitTraceExtractJobRequest</p>
 */
public class SubmitTraceExtractJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallBack")
    private String callBack;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private String params;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Url")
    private String url;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private SubmitTraceExtractJobRequest(Builder builder) {
        super(builder);
        this.callBack = builder.callBack;
        this.input = builder.input;
        this.params = builder.params;
        this.url = builder.url;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitTraceExtractJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return callBack
     */
    public String getCallBack() {
        return this.callBack;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return params
     */
    public String getParams() {
        return this.params;
    }

    /**
     * @return url
     */
    public String getUrl() {
        return this.url;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<SubmitTraceExtractJobRequest, Builder> {
        private String callBack; 
        private String input; 
        private String params; 
        private String url; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(SubmitTraceExtractJobRequest request) {
            super(request);
            this.callBack = request.callBack;
            this.input = request.input;
            this.params = request.params;
            this.url = request.url;
            this.userData = request.userData;
        } 

        /**
         * <p>The callback URL for job results. Only HTTP URLs are supported.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/callback">http://example.com/callback</a></p>
         */
        public Builder callBack(String callBack) {
            this.putQueryParameter("CallBack", callBack);
            this.callBack = callBack;
            return this;
        }

        /**
         * <p>The OSS address of the input file for trace watermark extraction.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Bucket&quot;:&quot;example&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example.mp4&quot;}</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>Parameters for the extraction job, specified as a JSON string. The following parameter is supported:</p>
         * <ul>
         * <li><p>m3u8Type: The algorithm type. Default: v1.</p>
         * <ul>
         * <li><p>v1: Extracts an M3U8 file with an absolute path.</p>
         * </li>
         * <li><p>v2: Extracts an M3U8 file with a relative path.</p>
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
         * <p>A publicly accessible URL of the video file. If specified, this URL is used as the job input and takes precedence over the Input parameter.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com/video/test.mp4">http://www.example.com/video/test.mp4</a></p>
         */
        public Builder url(String url) {
            this.putQueryParameter("Url", url);
            this.url = url;
            return this;
        }

        /**
         * <p>User-defined data. Maximum length: 1,024 bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public SubmitTraceExtractJobRequest build() {
            return new SubmitTraceExtractJobRequest(this);
        } 

    } 

}
