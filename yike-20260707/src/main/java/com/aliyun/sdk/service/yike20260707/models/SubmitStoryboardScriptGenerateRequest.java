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
 * {@link SubmitStoryboardScriptGenerateRequest} extends {@link RequestModel}
 *
 * <p>SubmitStoryboardScriptGenerateRequest</p>
 */
public class SubmitStoryboardScriptGenerateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AvatarPortrait")
    private String avatarPortrait;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DurationTargetSeconds")
    private String durationTargetSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableAvatar")
    private String enableAvatar;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OverwriteShots")
    private Boolean overwriteShots;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScriptParams")
    private String scriptParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScriptType")
    private String scriptType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String storyboardId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TextContent")
    private String textContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TextType")
    private String textType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserMaterials")
    private String userMaterials;

    private SubmitStoryboardScriptGenerateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.avatarPortrait = builder.avatarPortrait;
        this.durationTargetSeconds = builder.durationTargetSeconds;
        this.enableAvatar = builder.enableAvatar;
        this.overwriteShots = builder.overwriteShots;
        this.scriptParams = builder.scriptParams;
        this.scriptType = builder.scriptType;
        this.storyboardId = builder.storyboardId;
        this.textContent = builder.textContent;
        this.textType = builder.textType;
        this.userMaterials = builder.userMaterials;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitStoryboardScriptGenerateRequest create() {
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
     * @return avatarPortrait
     */
    public String getAvatarPortrait() {
        return this.avatarPortrait;
    }

    /**
     * @return durationTargetSeconds
     */
    public String getDurationTargetSeconds() {
        return this.durationTargetSeconds;
    }

    /**
     * @return enableAvatar
     */
    public String getEnableAvatar() {
        return this.enableAvatar;
    }

    /**
     * @return overwriteShots
     */
    public Boolean getOverwriteShots() {
        return this.overwriteShots;
    }

    /**
     * @return scriptParams
     */
    public String getScriptParams() {
        return this.scriptParams;
    }

    /**
     * @return scriptType
     */
    public String getScriptType() {
        return this.scriptType;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    /**
     * @return textContent
     */
    public String getTextContent() {
        return this.textContent;
    }

    /**
     * @return textType
     */
    public String getTextType() {
        return this.textType;
    }

    /**
     * @return userMaterials
     */
    public String getUserMaterials() {
        return this.userMaterials;
    }

    public static final class Builder extends Request.Builder<SubmitStoryboardScriptGenerateRequest, Builder> {
        private String regionId; 
        private String avatarPortrait; 
        private String durationTargetSeconds; 
        private String enableAvatar; 
        private Boolean overwriteShots; 
        private String scriptParams; 
        private String scriptType; 
        private String storyboardId; 
        private String textContent; 
        private String textType; 
        private String userMaterials; 

        private Builder() {
            super();
        } 

        private Builder(SubmitStoryboardScriptGenerateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.avatarPortrait = request.avatarPortrait;
            this.durationTargetSeconds = request.durationTargetSeconds;
            this.enableAvatar = request.enableAvatar;
            this.overwriteShots = request.overwriteShots;
            this.scriptParams = request.scriptParams;
            this.scriptType = request.scriptType;
            this.storyboardId = request.storyboardId;
            this.textContent = request.textContent;
            this.textType = request.textType;
            this.userMaterials = request.userMaterials;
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
         * <p>The virtual avatar.</p>
         * 
         * <strong>example:</strong>
         * <p>17813820e2f7***301</p>
         */
        public Builder avatarPortrait(String avatarPortrait) {
            this.putQueryParameter("AvatarPortrait", avatarPortrait);
            this.avatarPortrait = avatarPortrait;
            return this;
        }

        /**
         * <p>The duration.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder durationTargetSeconds(String durationTargetSeconds) {
            this.putQueryParameter("DurationTargetSeconds", durationTargetSeconds);
            this.durationTargetSeconds = durationTargetSeconds;
            return this;
        }

        /**
         * <p>Specifies whether to enable the avatar.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableAvatar(String enableAvatar) {
            this.putQueryParameter("EnableAvatar", enableAvatar);
            this.enableAvatar = enableAvatar;
            return this;
        }

        /**
         * <p>Specifies whether to completely replace the existing shots. This is a Boolean value. Default value: false. If this parameter is set to false and the existing shots are not empty, the request is rejected. If this parameter is set to true, the generated script completely replaces the shots[] array.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder overwriteShots(Boolean overwriteShots) {
            this.putQueryParameter("OverwriteShots", overwriteShots);
            this.overwriteShots = overwriteShots;
            return this;
        }

        /**
         * <p>The script generation parameters in JSON string format. Fields for the default policy include theme, sellingPoints (an array of selling points), shotCount (the expected number of shots), and styleOverride. If not specified, the system uses the storyboard metadata by default. Fields for the broadcast policy include TextType (the system rejects a value of 1. Version 1 only supports the voiceover script semantics, which is 2), TextContent (voiceover script text or an HTTP/HTTPS URL, up to 10,000 characters), SubjectAnchor, VisualComposition, and ShotlistSpec (whitelist: financial and creator-talk).</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;TextContent&quot;:&quot;Welcome to today&quot;s financial news briefing. xxx, that concludes today&quot;s financial news briefing. Thank you for watching.&quot;}</p>
         */
        public Builder scriptParams(String scriptParams) {
            this.putQueryParameter("ScriptParams", scriptParams);
            this.scriptParams = scriptParams;
            return this;
        }

        /**
         * <p>The routing key for the script generation policy. If not specified, the default policy is used. Valid values: briefing-voiceover (news voiceover) and creator-talk (creator talk). Invalid values are rejected.</p>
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
         * <p>The storyboard ID returned by CreateStoryboard.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx134xxx</p>
         */
        public Builder storyboardId(String storyboardId) {
            this.putQueryParameter("StoryboardId", storyboardId);
            this.storyboardId = storyboardId;
            return this;
        }

        /**
         * <p>The text content entered by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>script</p>
         */
        public Builder textContent(String textContent) {
            this.putQueryParameter("TextContent", textContent);
            this.textContent = textContent;
            return this;
        }

        /**
         * <p>The text type.</p>
         * 
         * <strong>example:</strong>
         * <p>query</p>
         */
        public Builder textType(String textType) {
            this.putQueryParameter("TextType", textType);
            this.textType = textType;
            return this;
        }

        /**
         * <p>The user materials.</p>
         * 
         * <strong>example:</strong>
         * <p>12312312***</p>
         */
        public Builder userMaterials(String userMaterials) {
            this.putQueryParameter("UserMaterials", userMaterials);
            this.userMaterials = userMaterials;
            return this;
        }

        @Override
        public SubmitStoryboardScriptGenerateRequest build() {
            return new SubmitStoryboardScriptGenerateRequest(this);
        } 

    } 

}
