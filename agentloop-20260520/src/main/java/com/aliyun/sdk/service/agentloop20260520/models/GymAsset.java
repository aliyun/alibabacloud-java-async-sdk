// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link GymAsset} extends {@link TeaModel}
 *
 * <p>GymAsset</p>
 */
public class GymAsset extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("assetId")
    private String assetId;

    @com.aliyun.core.annotation.NameInMap("available")
    private Boolean available;

    @com.aliyun.core.annotation.NameInMap("byteSize")
    private Long byteSize;

    @com.aliyun.core.annotation.NameInMap("canPreview")
    private Boolean canPreview;

    @com.aliyun.core.annotation.NameInMap("content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("digest")
    private String digest;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    @com.aliyun.core.annotation.NameInMap("relativePath")
    private String relativePath;

    @com.aliyun.core.annotation.NameInMap("selectable")
    private Boolean selectable;

    @com.aliyun.core.annotation.NameInMap("targetId")
    private String targetId;

    @com.aliyun.core.annotation.NameInMap("version")
    private String version;

    private GymAsset(Builder builder) {
        this.assetId = builder.assetId;
        this.available = builder.available;
        this.byteSize = builder.byteSize;
        this.canPreview = builder.canPreview;
        this.content = builder.content;
        this.digest = builder.digest;
        this.name = builder.name;
        this.reason = builder.reason;
        this.relativePath = builder.relativePath;
        this.selectable = builder.selectable;
        this.targetId = builder.targetId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GymAsset create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetId
     */
    public String getAssetId() {
        return this.assetId;
    }

    /**
     * @return available
     */
    public Boolean getAvailable() {
        return this.available;
    }

    /**
     * @return byteSize
     */
    public Long getByteSize() {
        return this.byteSize;
    }

    /**
     * @return canPreview
     */
    public Boolean getCanPreview() {
        return this.canPreview;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return digest
     */
    public String getDigest() {
        return this.digest;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return relativePath
     */
    public String getRelativePath() {
        return this.relativePath;
    }

    /**
     * @return selectable
     */
    public Boolean getSelectable() {
        return this.selectable;
    }

    /**
     * @return targetId
     */
    public String getTargetId() {
        return this.targetId;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder {
        private String assetId; 
        private Boolean available; 
        private Long byteSize; 
        private Boolean canPreview; 
        private String content; 
        private String digest; 
        private String name; 
        private String reason; 
        private String relativePath; 
        private Boolean selectable; 
        private String targetId; 
        private String version; 

        private Builder() {
        } 

        private Builder(GymAsset model) {
            this.assetId = model.assetId;
            this.available = model.available;
            this.byteSize = model.byteSize;
            this.canPreview = model.canPreview;
            this.content = model.content;
            this.digest = model.digest;
            this.name = model.name;
            this.reason = model.reason;
            this.relativePath = model.relativePath;
            this.selectable = model.selectable;
            this.targetId = model.targetId;
            this.version = model.version;
        } 

        /**
         * <p>The asset ID in the snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>prompt-system</p>
         */
        public Builder assetId(String assetId) {
            this.assetId = assetId;
            return this;
        }

        /**
         * <p>Indicates whether the asset is available.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * <p>The size of the asset, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder byteSize(Long byteSize) {
            this.byteSize = byteSize;
            return this;
        }

        /**
         * <p>Indicates whether the asset content can be previewed in the current response.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder canPreview(Boolean canPreview) {
            this.canPreview = canPreview;
            return this;
        }

        /**
         * <p>The snapshot content, which is omitted when preview is unavailable or the return budget is exceeded.</p>
         * 
         * <strong>example:</strong>
         * <p>Please answer the user&quot;s question</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The SHA-256 digest of the asset content.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        public Builder digest(String digest) {
            this.digest = digest;
            return this;
        }

        /**
         * <p>The asset name.</p>
         * 
         * <strong>example:</strong>
         * <p>system.md</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The reason why the asset cannot be selected.</p>
         * 
         * <strong>example:</strong>
         * <p>The file is too large</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>The relative path of the asset in the snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>prompts/system.md</p>
         */
        public Builder relativePath(String relativePath) {
            this.relativePath = relativePath;
            return this;
        }

        /**
         * <p>Indicates whether the asset can be selected as an optimization target.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder selectable(Boolean selectable) {
            this.selectable = selectable;
            return this;
        }

        /**
         * <p>The optimization target identifier, preferring the asset relative path.</p>
         * 
         * <strong>example:</strong>
         * <p>prompts/system.md</p>
         */
        public Builder targetId(String targetId) {
            this.targetId = targetId;
            return this;
        }

        /**
         * <p>The skill version, applicable only to skill assets.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        public Builder version(String version) {
            this.version = version;
            return this;
        }

        public GymAsset build() {
            return new GymAsset(this);
        } 

    } 

}
