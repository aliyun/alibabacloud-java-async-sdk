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
 * {@link SubmitMontageJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitMontageJobRequest</p>
 */
public class SubmitMontageJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Config")
    @com.aliyun.core.annotation.Validation(required = true)
    private String config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    @com.aliyun.core.annotation.Validation(required = true)
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    private SubmitMontageJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.config = builder.config;
        this.input = builder.input;
        this.projectId = builder.projectId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitMontageJobRequest create() {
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
     * @return config
     */
    public String getConfig() {
        return this.config;
    }

    /**
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    public static final class Builder extends Request.Builder<SubmitMontageJobRequest, Builder> {
        private String regionId; 
        private String config; 
        private String input; 
        private String projectId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitMontageJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.config = request.config;
            this.input = request.input;
            this.projectId = request.projectId;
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
         * <p>Required. Pass a JSON string. To use the default configuration, specify <code>{}</code>.</p>
         * <ul>
         * <li>DurationTarget specifies the target duration in seconds. Valid values: 1.5 to 600. AspectRatio specifies the aspect ratio. Valid values: <code>9:16</code> (default), <code>16:9</code>, or <code>1:1</code>.</li>
         * <li>Voiceover configures the voiceover settings. SubtitleEnabled specifies whether to enable voiceover subtitles. PreserveOriginalAudio specifies whether to preserve the original audio of the source materials. By default, voiceover is enabled, while automatic subtitles and original audio preservation are disabled.</li>
         * <li>OutputMediaConfig specifies the width, height, and frame rate. AutoRepair configures the automatic repair settings.</li>
         * <li>Shots, Supplement, and Assemble configure the storyboard, supplementary materials, and editing, respectively. To retrieve only the timeline, specify <code>{&quot;Assemble&quot;:{&quot;RenderEnabled&quot;:false}}</code>. For reference editing, use ReferenceEditing.</li>
         * </ul>
         * <p>For the default values, conditions, and examples of each subfield, refer to the operation description.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DurationTarget&quot;:30,&quot;AspectRatio&quot;:&quot;9:16&quot;,&quot;Voiceover&quot;:{&quot;VoiceId&quot;:&quot;long****yue&quot;},&quot;SubtitleEnabled&quot;:false}</p>
         */
        public Builder config(String config) {
            this.putQueryParameter("Config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>Required. A JSON string that contains at least <code>Media</code> and <code>Prompt</code>.</p>
         * <ul>
         * <li><code>Media</code> is an array of 1 to 50 media assets. For each asset, specify <code>MediaId</code> or <code>MediaUrl</code>. You cannot specify both. If you specify a URL, you must set <code>Type</code> to <code>video</code> or <code>image</code>. You can use <code>Description</code> to describe the asset.</li>
         * <li><code>Prompt</code> specifies the editing requirements and must be 1 to 20,000 characters in length. You must specify this parameter even if a voiceover script is provided.</li>
         * <li><code>CreativeScript</code> specifies the voiceover script. If you specify this parameter, only one storyboard is generated.</li>
         * <li>You can use <code>Products</code> to provide products and selling points, use <code>StructureDescription</code> to describe the narrative structure, and use <code>ReferenceMedia</code> to specify an independent reference video.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Media&quot;:[{&quot;MediaId&quot;:&quot;4a5f<strong><strong>e297&quot;,&quot;Type&quot;:&quot;video&quot;},{&quot;MediaId&quot;:&quot;c196</strong></strong>80fa&quot;,&quot;Type&quot;:&quot;video&quot;}],&quot;Prompt&quot;:&quot;Edit a hoodie showcase video. First show the upper-body fit, then show the fabric and cuff details, and add a Chinese voiceover.&quot;}</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>Optional. The ID of an existing editing project. The ID must be 1 to 64 characters in length. You can omit this parameter for the first use. The system automatically creates a project and returns the ProjectId. To query the task progress, use the returned JobId.</p>
         * 
         * <strong>example:</strong>
         * <p>6f2d****42aa</p>
         */
        public Builder projectId(String projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        @Override
        public SubmitMontageJobRequest build() {
            return new SubmitMontageJobRequest(this);
        } 

    } 

}
