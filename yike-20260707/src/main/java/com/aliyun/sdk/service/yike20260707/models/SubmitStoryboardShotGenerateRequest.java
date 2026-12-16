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
 * {@link SubmitStoryboardShotGenerateRequest} extends {@link RequestModel}
 *
 * <p>SubmitStoryboardShotGenerateRequest</p>
 */
public class SubmitStoryboardShotGenerateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private String params;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShotIds")
    private String shotIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private SubmitStoryboardShotGenerateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.mode = builder.mode;
        this.params = builder.params;
        this.shotIds = builder.shotIds;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitStoryboardShotGenerateRequest create() {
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
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return params
     */
    public String getParams() {
        return this.params;
    }

    /**
     * @return shotIds
     */
    public String getShotIds() {
        return this.shotIds;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder extends Request.Builder<SubmitStoryboardShotGenerateRequest, Builder> {
        private String regionId; 
        private String mode; 
        private String params; 
        private String shotIds; 
        private String storyboardId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitStoryboardShotGenerateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.mode = request.mode;
            this.params = request.params;
            this.shotIds = request.shotIds;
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
         * <p>For short drama generation, an empty string or an omitted value indicates parallel generation. The value serial indicates one-click continuous shot generation for all shots in the storyboard. This field can be omitted during fix operations. If explicitly specified, the value must match the mode of the source quality inspection task.</p>
         * 
         * <strong>example:</strong>
         * <p>serial</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The composite task parameters for short drama generation, formatted as a JSON object string. Set action=review to enable quality inspection, or action=fix to perform fix operations. For fix operations, the issues field is required. Each item in issues must contain a shotId and a non-empty array of problemId strings. You can use sourceJobId to specify the job ID of the source quality inspection. The requestToken parameter can be used to deduplicate composite tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;action&quot;:&quot;review&quot;,&quot;requestToken&quot;:&quot;review-001&quot;}</p>
         */
        public Builder params(String params) {
            this.putQueryParameter("Params", params);
            this.params = params;
            return this;
        }

        /**
         * <p>Required for parallel generation. The IDs of the shots to generate. All specified IDs must exist in the shots[] array of the storyboard. If any ID does not exist, the entire batch is rejected. Shots that are already being generated are included in the batch without duplicate submissions. Omit this field for serial generation and fix operations.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;[&quot;shot_001&quot;,&quot;shot_002&quot;]&quot;</p>
         */
        public Builder shotIds(String shotIds) {
            this.putQueryParameter("ShotIds", shotIds);
            this.shotIds = shotIds;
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
        public SubmitStoryboardShotGenerateRequest build() {
            return new SubmitStoryboardShotGenerateRequest(this);
        } 

    } 

}
