// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link PaiDashboardImportMountSummary} extends {@link TeaModel}
 *
 * <p>PaiDashboardImportMountSummary</p>
 */
public class PaiDashboardImportMountSummary extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Types")
    private java.util.List<String> types;

    private PaiDashboardImportMountSummary(Builder builder) {
        this.count = builder.count;
        this.status = builder.status;
        this.types = builder.types;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PaiDashboardImportMountSummary create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return types
     */
    public java.util.List<String> getTypes() {
        return this.types;
    }

    public static final class Builder {
        private Integer count; 
        private String status; 
        private java.util.List<String> types; 

        private Builder() {
        } 

        private Builder(PaiDashboardImportMountSummary model) {
            this.count = model.count;
            this.status = model.status;
            this.types = model.types;
        } 

        /**
         * <p>The number of read-only mounts.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The publish status of the import configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>Published</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The types of mounted datasets.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;nas&quot;]</p>
         */
        public Builder types(java.util.List<String> types) {
            this.types = types;
            return this;
        }

        public PaiDashboardImportMountSummary build() {
            return new PaiDashboardImportMountSummary(this);
        } 

    } 

}
