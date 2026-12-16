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
 * {@link SubmitStoryboardMaterialGenerateRequest} extends {@link RequestModel}
 *
 * <p>SubmitStoryboardMaterialGenerateRequest</p>
 */
public class SubmitStoryboardMaterialGenerateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GenerateType")
    private String generateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MaterialIds")
    private String materialIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private SubmitStoryboardMaterialGenerateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.generateType = builder.generateType;
        this.materialIds = builder.materialIds;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitStoryboardMaterialGenerateRequest create() {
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
     * @return generateType
     */
    public String getGenerateType() {
        return this.generateType;
    }

    /**
     * @return materialIds
     */
    public String getMaterialIds() {
        return this.materialIds;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder extends Request.Builder<SubmitStoryboardMaterialGenerateRequest, Builder> {
        private String regionId; 
        private String generateType; 
        private String materialIds; 
        private String storyboardId; 

        private Builder() {
            super();
        } 

        private Builder(SubmitStoryboardMaterialGenerateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.generateType = request.generateType;
            this.materialIds = request.materialIds;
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
         * <p>The generation type.</p>
         * 
         * <strong>example:</strong>
         * <p>generateType</p>
         */
        public Builder generateType(String generateType) {
            this.putQueryParameter("GenerateType", generateType);
            this.generateType = generateType;
            return this;
        }

        /**
         * <p>The list of target material IDs in the form of a JSON array string. All specified IDs must exist in the materials[] array of the storyboard. Only materials whose sourceType is ai_generated and that have a description or prompt can be submitted. Materials of the asset type are rejected. The operation is idempotent per object: materials that are already being generated are not resubmitted.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;[&quot;mat_001&quot;,&quot;mat_002&quot;]&quot;</p>
         */
        public Builder materialIds(String materialIds) {
            this.putQueryParameter("MaterialIds", materialIds);
            this.materialIds = materialIds;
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
        public SubmitStoryboardMaterialGenerateRequest build() {
            return new SubmitStoryboardMaterialGenerateRequest(this);
        } 

    } 

}
