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
 * {@link SubmitVideoRemakeRenderJobRequest} extends {@link RequestModel}
 *
 * <p>SubmitVideoRemakeRenderJobRequest</p>
 */
public class SubmitVideoRemakeRenderJobRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Input")
    private String input;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemakeParams")
    private String remakeParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemakeType")
    private String remakeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RenderParams")
    private String renderParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private SubmitVideoRemakeRenderJobRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.input = builder.input;
        this.remakeParams = builder.remakeParams;
        this.remakeType = builder.remakeType;
        this.renderParams = builder.renderParams;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitVideoRemakeRenderJobRequest create() {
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
     * @return input
     */
    public String getInput() {
        return this.input;
    }

    /**
     * @return remakeParams
     */
    public String getRemakeParams() {
        return this.remakeParams;
    }

    /**
     * @return remakeType
     */
    public String getRemakeType() {
        return this.remakeType;
    }

    /**
     * @return renderParams
     */
    public String getRenderParams() {
        return this.renderParams;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<SubmitVideoRemakeRenderJobRequest, Builder> {
        private String regionId; 
        private String input; 
        private String remakeParams; 
        private String remakeType; 
        private String renderParams; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(SubmitVideoRemakeRenderJobRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.input = request.input;
            this.remakeParams = request.remakeParams;
            this.remakeType = request.remakeType;
            this.renderParams = request.renderParams;
            this.userData = request.userData;
        } 

        /**
         * <p>从请求域名映射的地域标识，沿用现有地域路由规则。</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Required. The input materials. This is a JSON string with the following structure:</p>
         * <ul>
         * <li>Medias (Array<Object>, required): The list of media assets. It must contain exactly one video object. This is not the entry point for batch remakes. It includes:<ul>
         * <li>Type (String, required): The media asset type. Valid value: video (case-insensitive).</li>
         * <li>Url (String, mutually exclusive with MediaId): The URL of the original video. It must start with http:// or https:// and be up to 2,048 characters in length. Unregistered URLs are automatically registered as media assets.</li>
         * <li>MediaId (String, mutually exclusive with Url): The ID of the registered video media asset. If both Url and MediaId are provided, MediaId takes precedence.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;Medias&quot;: [
         *     {
         *       &quot;Type&quot;: &quot;video&quot;,
         *       &quot;Url&quot;: &quot;<a href="https://example.com/source.mp4">https://example.com/source.mp4</a>&quot;
         *     }
         *   ]
         * }</p>
         */
        public Builder input(String input) {
            this.putQueryParameter("Input", input);
            this.input = input;
            return this;
        }

        /**
         * <p>Required. The remake parameters. This is a JSON string up to 65,536 characters in length. It has the following structure:</p>
         * <ul>
         * <li>Product (Object, conditionally required): The product replacement information. Required for structure-remake. For element-remake, at least one of Product, a non-empty AvatarList, or BackgroundImage must be provided.<ul>
         * <li>OriginalProductName (String, required): The name of the product or brand in the original video.</li>
         * <li>NewProduct (Object, required): The new product information. ProductName, Description, and ProductImages are required. ProductImages is a non-empty array of HTTP(S) image URLs. ProductKnowledge, SellingPoints, OriginalPrice, CurrentPrice, and Discount are optional.</li>
         * </ul>
         * </li>
         * <li>AvatarList (Array<Object>, optional): The list of avatars to replace. Up to 5 items. For each item, NewAvatarImages is required and non-empty, supporting HTTP(S) URLs or image MediaIds. OriginalAvatarImage is optional for a single avatar and required for multiple avatars, and must be unique within the list. AvatarName is optional, up to 64 characters, and cannot contain leading or trailing spaces, line breaks, tabs, or parentheses.</li>
         * <li>BackgroundImage (String, optional): Supported only for element-remake. The HTTP(S) URL of the background replacement image. Up to 2,048 characters in length.</li>
         * <li>ReferenceAudio (String, optional): The HTTP(S) URL of the reference audio for resynthesizing the voiceover. Up to 2,048 characters in length. If provided along with RenderParams.TTS.VoiceUrl, the two values must be identical.</li>
         * <li>VoiceoverLanguage (String, optional): The voiceover language. Valid values: zh, en, es, pt, fr, de, ja, ko, and ar. Default value: zh.</li>
         * <li>AdditionalRequirements (String, optional): Additional remake requirements or the scope of element replacement. Up to 2,000 characters in length.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;Product&quot;: {
         *     &quot;OriginalProductName&quot;: &quot;Original product name&quot;,
         *     &quot;NewProduct&quot;: {
         *       &quot;ProductName&quot;: &quot;New product name&quot;,
         *       &quot;Description&quot;: &quot;New product description&quot;,
         *       &quot;ProductImages&quot;: [
         *         &quot;<a href="https://example.com/product-front.png">https://example.com/product-front.png</a>&quot;,
         *         &quot;<a href="https://example.com/product-side.png">https://example.com/product-side.png</a>&quot;
         *       ],
         *       &quot;ProductKnowledge&quot;: &quot;Physical knowledge such as product material and usage instructions&quot;
         *     }
         *   },
         *   &quot;AvatarList&quot;: [
         *     {
         *       &quot;OriginalAvatarImage&quot;: &quot;<a href="https://example.com/original-avatar-a.png">https://example.com/original-avatar-a.png</a>&quot;,
         *       &quot;NewAvatarImages&quot;: [
         *         &quot;<a href="https://example.com/new-avatar-a.png">https://example.com/new-avatar-a.png</a>&quot;
         *       ],
         *       &quot;AvatarName&quot;: &quot;New avatar A&quot;
         *     },
         *     {
         *       &quot;OriginalAvatarImage&quot;: &quot;<a href="https://example.com/original-avatar-b.png">https://example.com/original-avatar-b.png</a>&quot;,
         *       &quot;NewAvatarImages&quot;: [
         *         &quot;<a href="https://example.com/new-avatar-b.png">https://example.com/new-avatar-b.png</a>&quot;
         *       ],
         *       &quot;AvatarName&quot;: &quot;New avatar B&quot;
         *     }
         *   ],
         *   &quot;VoiceoverLanguage&quot;: &quot;zh&quot;,
         *   &quot;AdditionalRequirements&quot;: &quot;Preserve the narrative and shot pacing, and do not add unverified selling points.&quot;
         * }</p>
         */
        public Builder remakeParams(String remakeParams) {
            this.putQueryParameter("RemakeParams", remakeParams);
            this.remakeParams = remakeParams;
            return this;
        }

        /**
         * <p>Required. The remake type. No default value. Valid values:</p>
         * <ul>
         * <li>structure-remake: Structure remake. Regenerates content based on the narrative, shot sequence, and pacing of the original video.</li>
         * <li>element-remake: Element remake. Replaces specified products, avatars, or backgrounds while preserving unspecified content as much as possible.
         * If this parameter is missing or an invalid value is provided, InvalidParameter is returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>element-remake</p>
         */
        public Builder remakeType(String remakeType) {
            this.putQueryParameter("RemakeType", remakeType);
            this.remakeType = remakeType;
            return this;
        }

        /**
         * <p>Required. The rendering parameters. This is a JSON string with the following structure:</p>
         * <ul>
         * <li>Resolution (String, required): The output resolution. Valid values: 720P and 1080P.</li>
         * <li>AspectRatio (String, optional): The video aspect ratio. Valid values: 9:16, 16:9, and 1:1. Default value: 9:16.</li>
         * <li>WithSubtitles (Boolean, optional): Specifies whether to additionally generate voiceover subtitles. Default value: shutdown.</li>
         * <li>Lite (Boolean, optional): The lightweight rendering switch. A value of true enables the lightweight pattern. Default value: standard pattern.</li>
         * <li>TTS (Object, optional): The speech synthesis configuration.<ul>
         * <li>VoiceUrl (String, optional): The HTTP(S) URL of the reference voice. If specified, this voice is used for the voiceover throughout the entire video.</li>
         * </ul>
         * </li>
         * <li>Bgm (String, optional): The HTTP(S) URL or media asset ID of the background music.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;Resolution&quot;: &quot;1080P&quot;,
         *   &quot;AspectRatio&quot;: &quot;9:16&quot;,
         *   &quot;WithSubtitles&quot;: false,
         *   &quot;Lite&quot;: false,
         *   &quot;TTS&quot;: {
         *     &quot;VoiceUrl&quot;: &quot;<a href="https://example.com/voice.mp3">https://example.com/voice.mp3</a>&quot;
         *   },
         *   &quot;Bgm&quot;: &quot;<a href="https://example.com/bgm.mp3">https://example.com/bgm.mp3</a>&quot;
         * }</p>
         */
        public Builder renderParams(String renderParams) {
            this.putQueryParameter("RenderParams", renderParams);
            this.renderParams = renderParams;
            return this;
        }

        /**
         * <p>The custom parameters. This is a JSON string that is passed through as-is in query and final-state callback results. The system reserves the NotifyAddress field for the callback URL, which is invoked after the task reaches its final state.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;NotifyAddress&quot;: &quot;<a href="https://example.com/callback">https://example.com/callback</a>&quot;
         * }</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public SubmitVideoRemakeRenderJobRequest build() {
            return new SubmitVideoRemakeRenderJobRequest(this);
        } 

    } 

}
