// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomRunAsset} extends {@link TeaModel}
 *
 * <p>CleanRoomRunAsset</p>
 */
public class CleanRoomRunAsset extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("assetVersion")
    private Integer assetVersion;

    @com.aliyun.core.annotation.NameInMap("ref")
    private String ref;

    @com.aliyun.core.annotation.NameInMap("snapshotId")
    private Long snapshotId;

    private CleanRoomRunAsset(Builder builder) {
        this.assetVersion = builder.assetVersion;
        this.ref = builder.ref;
        this.snapshotId = builder.snapshotId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomRunAsset create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetVersion
     */
    public Integer getAssetVersion() {
        return this.assetVersion;
    }

    /**
     * @return ref
     */
    public String getRef() {
        return this.ref;
    }

    /**
     * @return snapshotId
     */
    public Long getSnapshotId() {
        return this.snapshotId;
    }

    public static final class Builder {
        private Integer assetVersion; 
        private String ref; 
        private Long snapshotId; 

        private Builder() {
        } 

        private Builder(CleanRoomRunAsset model) {
            this.assetVersion = model.assetVersion;
            this.ref = model.ref;
            this.snapshotId = model.snapshotId;
        } 

        /**
         * <p>The asset version frozen at runtime.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder assetVersion(Integer assetVersion) {
            this.assetVersion = assetVersion;
            return this;
        }

        /**
         * <p>The asset referenced at runtime, in the format of <participant alias>.<asset alias>.</p>
         * 
         * <strong>example:</strong>
         * <p>owner.trips</p>
         */
        public Builder ref(String ref) {
            this.ref = ref;
            return this;
        }

        /**
         * <p>The Paimon snapshot ID frozen at runtime.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder snapshotId(Long snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }

        public CleanRoomRunAsset build() {
            return new CleanRoomRunAsset(this);
        } 

    } 

}
