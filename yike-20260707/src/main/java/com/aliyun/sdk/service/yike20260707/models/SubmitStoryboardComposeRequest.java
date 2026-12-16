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
 * {@link SubmitStoryboardComposeRequest} extends {@link RequestModel}
 *
 * <p>SubmitStoryboardComposeRequest</p>
 */
public class SubmitStoryboardComposeRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ComposeParams")
    private String composeParams;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private SubmitStoryboardComposeRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.composeParams = builder.composeParams;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitStoryboardComposeRequest create() {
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
     * @return composeParams
     */
    public String getComposeParams() {
        return this.composeParams;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder extends Request.Builder<SubmitStoryboardComposeRequest, Builder> {
        private String regionId; 
        private String composeParams; 
        private String storyboardId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitStoryboardComposeRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.composeParams = request.composeParams;
            this.storyboardId = request.storyboardId;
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
         * <p>The composition parameters in JSON string format. This parameter is optional. Fields:</p>
         * <ul>
         * <li>subtitleParams (Object): The subtitle parameter object, which is passed through to the engine as-is.</li>
         * <li>bgmUrl (String): The URL of the background music. The URL must start with http:// or https:// and be no more than 2,048 characters in length. Otherwise, the request is rejected.</li>
         * <li>shotIds (Array): The array of shot IDs that participate in the composition and their sequence. By default, all completed shots are used. If this field is specified, each item must be a completed shot that has the status of completed and video artifacts generated. Otherwise, the request is rejected.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>&quot;{&quot;bgmUrl&quot;:&quot;<a href="https://example.com/bgm.mp3%5C%22,%5C%22shotIds%5C%22:%5B%5C%22shot_001%5C%22,%5C%22shot_002%5C%22%5D%7D">https://example.com/bgm.mp3\&quot;,\&quot;shotIds\&quot;:[\&quot;shot_001\&quot;,\&quot;shot_002\&quot;]}</a>&quot;</p>
         */
        public Builder composeParams(String composeParams) {
            this.putQueryParameter("ComposeParams", composeParams);
            this.composeParams = composeParams;
            return this;
        }

        /**
         * <p>The storyboard ID.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx134xxx</p>
         */
        public Builder storyboardId(String storyboardId) {
            this.putQueryParameter("StoryboardId", storyboardId);
            this.storyboardId = storyboardId;
            return this;
        }

        @Override
        public SubmitStoryboardComposeRequest build() {
            return new SubmitStoryboardComposeRequest(this);
        } 

    } 

}
