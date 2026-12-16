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
 * {@link CreateStoryboardRequest} extends {@link RequestModel}
 *
 * <p>CreateStoryboardRequest</p>
 */
public class CreateStoryboardRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AspectRatio")
    private String aspectRatio;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomParams")
    private String customParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Language")
    private String language;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resolution")
    private String resolution;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScriptType")
    private String scriptType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScriptUrl")
    private String scriptUrl;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String storyboardType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Style")
    private String style;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VideoModel")
    private String videoModel;

    private CreateStoryboardRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.aspectRatio = builder.aspectRatio;
        this.customParams = builder.customParams;
        this.language = builder.language;
        this.name = builder.name;
        this.resolution = builder.resolution;
        this.scriptType = builder.scriptType;
        this.scriptUrl = builder.scriptUrl;
        this.storyboardType = builder.storyboardType;
        this.style = builder.style;
        this.userData = builder.userData;
        this.videoModel = builder.videoModel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateStoryboardRequest create() {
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
     * @return aspectRatio
     */
    public String getAspectRatio() {
        return this.aspectRatio;
    }

    /**
     * @return customParams
     */
    public String getCustomParams() {
        return this.customParams;
    }

    /**
     * @return language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return resolution
     */
    public String getResolution() {
        return this.resolution;
    }

    /**
     * @return scriptType
     */
    public String getScriptType() {
        return this.scriptType;
    }

    /**
     * @return scriptUrl
     */
    public String getScriptUrl() {
        return this.scriptUrl;
    }

    /**
     * @return storyboardType
     */
    public String getStoryboardType() {
        return this.storyboardType;
    }

    /**
     * @return style
     */
    public String getStyle() {
        return this.style;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    /**
     * @return videoModel
     */
    public String getVideoModel() {
        return this.videoModel;
    }

    public static final class Builder extends Request.Builder<CreateStoryboardRequest, Builder> {
        private String regionId; 
        private String aspectRatio; 
        private String customParams; 
        private String language; 
        private String name; 
        private String resolution; 
        private String scriptType; 
        private String scriptUrl; 
        private String storyboardType; 
        private String style; 
        private String userData; 
        private String videoModel; 

        private Builder() {
            super();
        } 

        private Builder(CreateStoryboardRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.aspectRatio = request.aspectRatio;
            this.customParams = request.customParams;
            this.language = request.language;
            this.name = request.name;
            this.resolution = request.resolution;
            this.scriptType = request.scriptType;
            this.scriptUrl = request.scriptUrl;
            this.storyboardType = request.storyboardType;
            this.style = request.style;
            this.userData = request.userData;
            this.videoModel = request.videoModel;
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
         * <p>The aspect ratio. Valid values: 16:9, 9:16, 4:3, and 3:4. Other values are rejected. Default value: 9:16.</p>
         * 
         * <strong>example:</strong>
         * <p>9:16</p>
         */
        public Builder aspectRatio(String aspectRatio) {
            this.putQueryParameter("AspectRatio", aspectRatio);
            this.aspectRatio = aspectRatio;
            return this;
        }

        /**
         * <p>The optional configuration parameters used when running a custom action.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;paramKey&quot;:&quot;bizDate&quot;,&quot;paramType&quot;:&quot;STRING&quot;,&quot;paramValue&quot;:&quot;20260418&quot;}]</p>
         */
        public Builder customParams(String customParams) {
            this.putQueryParameter("CustomParams", customParams);
            this.customParams = customParams;
            return this;
        }

        /**
         * <p>The language. Default value: zh.
         * Supported languages: ar, de, en, es, fr, hi, id, ja, ko, ms, pt, ru, th, vi, yue, zh, and zh-tw.</p>
         * <ul>
         * <li>ar: Arabic</li>
         * <li>de: German</li>
         * <li>en: English</li>
         * <li>es: Spanish</li>
         * <li>fr: French</li>
         * <li>hi: Hindi</li>
         * <li>id: Indonesian</li>
         * <li>ja: Japanese</li>
         * <li>ko: Korean</li>
         * <li>ms: Malay</li>
         * <li>pt: Portuguese</li>
         * <li>ru: Russian</li>
         * <li>th: Thai</li>
         * <li>vi: Vietnamese</li>
         * <li>yue: Cantonese</li>
         * <li>zh: Chinese</li>
         * <li>zh-tw: Traditional Chinese</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder language(String language) {
            this.putQueryParameter("Language", language);
            this.language = language;
            return this;
        }

        /**
         * <p>The name of the storyboard. The name can be up to 64 characters in length. This parameter is optional and used only for display purposes.</p>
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
         * <p>The resolution. Valid values: 720P and 1080P. Default value: 1080P.</p>
         * 
         * <strong>example:</strong>
         * <p>720P</p>
         */
        public Builder resolution(String resolution) {
            this.putQueryParameter("Resolution", resolution);
            this.resolution = resolution;
            return this;
        }

        /**
         * <p>The scenario type. This is a scenario semantic declaration at the same level as StoryboardType, which determines the engine type used for delivering shot natural language semantics. This parameter is required when StoryboardType is set to marketing. Valid values: briefing-voiceover (news voiceover broadcasting) and creator-sales-oneshot (influencer sales one-shot). For other StoryboardType values, the default value is the StoryboardType itself. If explicitly specified, the value must match the StoryboardType. Otherwise, the request is rejected.</p>
         * 
         * <strong>example:</strong>
         * <p>briefing-voiceover</p>
         */
        public Builder scriptType(String scriptType) {
            this.putQueryParameter("ScriptType", scriptType);
            this.scriptType = scriptType;
            return this;
        }

        /**
         * <p>The URL used to download the script content.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://aiacs.comm/verify">http://aiacs.comm/verify</a>***</p>
         */
        public Builder scriptUrl(String scriptUrl) {
            this.putQueryParameter("ScriptUrl", scriptUrl);
            this.scriptUrl = scriptUrl;
            return this;
        }

        /**
         * <p>The storyboard type. Valid values: marketing (marketing scenarios), shortDrama (short drama scenarios), and general (general scenarios).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>marketing</p>
         */
        public Builder storyboardType(String storyboardType) {
            this.putQueryParameter("StoryboardType", storyboardType);
            this.storyboardType = storyboardType;
            return this;
        }

        /**
         * <p>The description of the visual style. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Minimalist tech style with bright colors</p>
         */
        public Builder style(String style) {
            this.putQueryParameter("Style", style);
            this.style = style;
            return this;
        }

        /**
         * <p>The custom parameters. The value must be a JSON-formatted string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;test&quot;: &quot;test123&quot;}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        /**
         * <p>The video model.</p>
         * 
         * <strong>example:</strong>
         * <p>Wonder-Pro</p>
         */
        public Builder videoModel(String videoModel) {
            this.putQueryParameter("VideoModel", videoModel);
            this.videoModel = videoModel;
            return this;
        }

        @Override
        public CreateStoryboardRequest build() {
            return new CreateStoryboardRequest(this);
        } 

    } 

}
