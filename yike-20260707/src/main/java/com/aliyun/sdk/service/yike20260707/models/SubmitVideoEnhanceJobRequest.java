// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link SubmitVideoEnhanceJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitVideoEnhanceJobRequest</p>
 */
public class SubmitVideoEnhanceJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Height")
    private Integer height;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobParams")
    private String jobParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Model")
    private String model;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Output")
    @com.aliyun.core.annotation.Validation(required = true)
    private String output;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetShortEdge")
    private Integer targetShortEdge;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Width")
    private Integer width;

    private SubmitVideoEnhanceJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.height = builder.height;
        this.input = builder.input;
        this.jobParams = builder.jobParams;
        this.model = builder.model;
        this.name = builder.name;
        this.output = builder.output;
        this.targetShortEdge = builder.targetShortEdge;
        this.userData = builder.userData;
        this.width = builder.width;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoEnhanceJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return height
     */
    public Integer getHeight() {
        return this.height;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return jobParams
     */
    public String getJobParams() {
        return this.jobParams;
    }

    /**
     * @return model
     */
    public String getModel() {
        return this.model;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return output
     */
    public String getOutput() {
        return this.output;
    }

    /**
     * @return targetShortEdge
     */
    public Integer getTargetShortEdge() {
        return this.targetShortEdge;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    /**
     * @return width
     */
    public Integer getWidth() {
        return this.width;
    }

    public static final class Builder extends Request.Builder<SubmitVideoEnhanceJobRequest, Builder> {
        private String regionId; 
        private Integer height; 
        private String input; 
        private String jobParams; 
        private String model; 
        private String name; 
        private String output; 
        private Integer targetShortEdge; 
        private String userData; 
        private Integer width; 

        private Builder() {
            super();
        } 

        private Builder(SubmitVideoEnhanceJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.height = request.height;
            this.input = request.input;
            this.jobParams = request.jobParams;
            this.model = request.model;
            this.name = request.name;
            this.output = request.output;
            this.targetShortEdge = request.targetShortEdge;
            this.userData = request.userData;
            this.width = request.width;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The height of the output resolution in pixels. Valid values: 240 to 1920. This parameter must be used together with Width and cannot be specified together with TargetShortEdge.</p>
         * 
         * <strong>example:</strong>
         * <p>1080</p>
         */
        public Builder height(Integer height) {
            this.putQueryParameter("Height", height);
            this.height = height;
            return this;
        }

        /**
         * <p>The input video configuration. The value is a JSON string that contains the following fields:</p>
         * <ul>
         * <li>Type: the input type. Valid values: <code>OSS</code> (an OSS storage path) and <code>Media</code> (a media asset ID).</li>
         * <li>Media: the OSS path or media asset ID.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;OSS&quot;,&quot;Media&quot;:&quot;oss://bucket/path.mp4&quot;} 
         * {&quot;Type&quot;:&quot;Media&quot;,&quot;Media&quot;:&quot;<Media asset ID>&quot;}</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>The job parameters. The value is a JSON string that contains the following fields:</p>
         * <ul>
         * <li>OutputFormat: the output format. Valid values: <code>mp4</code> and <code>mov</code>.</li>
         * <li>EncodeParams: the encoding parameters. This is an object that contains the following fields: Codec (the codec, valid values: <code>H264</code> and <code>H265</code>) and Bitrate (the target bitrate in Mbit/s, valid values: 1 to 100).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{ &quot;EncodeParams&quot;: {&quot;Codec&quot;: &quot;H265&quot;,&quot;Bitrate&quot;: 5 },&quot;OutputFormat&quot;:&quot;mov“}</p>
         */
        public Builder jobParams(String jobParams) {
            this.putQueryParameter("JobParams", jobParams);
            this.jobParams = jobParams;
            return this;
        }

        /**
         * <p>The enhancement model. Set the value to <code>WonderVSR-Pro</code>, which is the proprietary generative enhancement model of Wanjing Yike.</p>
         * 
         * <strong>example:</strong>
         * <p>WonderVSR-Pro</p>
         */
        public Builder model(String model) {
            this.putQueryParameter("Model", model);
            this.model = model;
            return this;
        }

        /**
         * <p>The name of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The output configuration. The value is a JSON string that contains the following fields:</p>
         * <ul>
         * <li>Type: the output type, which specifies the storage destination for the generated result. Valid values: <code>Auto</code> (automatically registers the result as a media asset in Wanjing Yike) and <code>OSS</code> (a custom Alibaba Cloud OSS path).</li>
         * <li>Media: the OSS path. This field is required when Type is set to <code>OSS</code>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;Auto&quot;} 
         * {&quot;Type&quot;:&quot;OSS&quot;,&quot;Media&quot;:&quot;oss://bucket/path.mp4&quot;}</p>
         */
        public Builder output(String output) {
            this.putQueryParameter("Output", output);
            this.output = output;
            return this;
        }

        /**
         * <p>The target short edge of the resolution. Valid values: <code>720</code> and <code>1080</code>.</p>
         * <blockquote>
         * <p>This parameter is required if Width and Height are not specified. In this case, the system automatically calculates the output Width and Height based on the aspect ratio of the input video.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        public Builder targetShortEdge(Integer targetShortEdge) {
            this.putQueryParameter("TargetShortEdge", targetShortEdge);
            this.targetShortEdge = targetShortEdge;
            return this;
        }

        /**
         * <p>The custom user data. The value is a JSON string that is returned as-is in the callback result.
         * The system reserves the NotifyAddress field, which specifies the callback URL. The system sends a callback request to this URL after the task is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;NotifyAddress&quot;: &quot;<a href="http://xxx.callback.url%22%7D">http://xxx.callback.url&quot;}</a></p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        /**
         * <p>The width of the output resolution in pixels. Valid values: 240 to 1920. This parameter must be used together with Height and cannot be specified together with TargetShortEdge.</p>
         * 
         * <strong>example:</strong>
         * <p>1920</p>
         */
        public Builder width(Integer width) {
            this.putQueryParameter("Width", width);
            this.width = width;
            return this;
        }

        @Override
        public SubmitVideoEnhanceJobRequest build() {
            return new SubmitVideoEnhanceJobRequest(this);
        } 

    } 

}
