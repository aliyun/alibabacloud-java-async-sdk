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
 * {@link UpdateStoryboardMaterialRequest} extends {@link RequestModel}
 *
 * <p>UpdateStoryboardMaterialRequest</p>
 */
public class UpdateStoryboardMaterialRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Materials")
    private String materials;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private UpdateStoryboardMaterialRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.materials = builder.materials;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateStoryboardMaterialRequest create() {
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
     * @return materials
     */
    public String getMaterials() {
        return this.materials;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder extends Request.Builder<UpdateStoryboardMaterialRequest, Builder> {
        private String regionId; 
        private String materials; 
        private String storyboardId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateStoryboardMaterialRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.materials = request.materials;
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
         * <p>The material information.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;materialType&quot;:&quot;image&quot;,&quot;sourceType&quot;:&quot;asset&quot;,&quot;assetUrl&quot;:&quot;<a href="http://aiacs.idlbv65r.prod.xaliyun.com/probe2.png%5C%22%7D%5D">http://aiacs.idlbv65r.prod.xaliyun.com/probe2.png\&quot;}]</a></p>
         */
        public Builder materials(String materials) {
            this.putQueryParameter("Materials", materials);
            this.materials = materials;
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
        public UpdateStoryboardMaterialRequest build() {
            return new UpdateStoryboardMaterialRequest(this);
        } 

    } 

}
