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
 * {@link UpdateStoryboardShotRequest} extends {@link RequestModel}
 *
 * <p>UpdateStoryboardShotRequest</p>
 */
public class UpdateStoryboardShotRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DurationSeconds")
    private String durationSeconds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShotDesc")
    private String shotDesc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ShotId")
    private String shotId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private UpdateStoryboardShotRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.durationSeconds = builder.durationSeconds;
        this.shotDesc = builder.shotDesc;
        this.shotId = builder.shotId;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateStoryboardShotRequest create() {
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
     * @return durationSeconds
     */
    public String getDurationSeconds() {
        return this.durationSeconds;
    }

    /**
     * @return shotDesc
     */
    public String getShotDesc() {
        return this.shotDesc;
    }

    /**
     * @return shotId
     */
    public String getShotId() {
        return this.shotId;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder extends Request.Builder<UpdateStoryboardShotRequest, Builder> {
        private String regionId; 
        private String durationSeconds; 
        private String shotDesc; 
        private String shotId; 
        private String storyboardId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateStoryboardShotRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.durationSeconds = request.durationSeconds;
            this.shotDesc = request.shotDesc;
            this.shotId = request.shotId;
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
         * <p>The new planned duration of the shot in integer seconds. Valid values: 3 to 30. This parameter is optional. If you do not specify this parameter, the original duration is retained, because updating the description usually does not require changing the duration. <strong>If the duration changes, you must specify this parameter.</strong> Non-numeric or out-of-range values are rejected.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder durationSeconds(String durationSeconds) {
            this.putQueryParameter("DurationSeconds", durationSeconds);
            this.durationSeconds = durationSeconds;
            return this;
        }

        /**
         * <p>The new natural language description of the shot. The description must be 2,048 characters or fewer and cannot be empty. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Close-up: The product is squeezed onto the back of the hand, showcasing its refreshing texture</p>
         */
        public Builder shotDesc(String shotDesc) {
            this.putQueryParameter("ShotDesc", shotDesc);
            this.shotDesc = shotDesc;
            return this;
        }

        /**
         * <p>The ID of the shot to update. The shot must already exist in the shots[] array of the storyboard. Otherwise, the request is rejected. You can obtain this ID from the shotId field in the shots[] array returned by GetStoryboard.</p>
         * 
         * <strong>example:</strong>
         * <p>shot_00x</p>
         */
        public Builder shotId(String shotId) {
            this.putQueryParameter("ShotId", shotId);
            this.shotId = shotId;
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
        public UpdateStoryboardShotRequest build() {
            return new UpdateStoryboardShotRequest(this);
        } 

    } 

}
