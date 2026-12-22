// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link SystemDisk} extends {@link TeaModel}
 *
 * <p>SystemDisk</p>
 */
public class SystemDisk extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Category")
    @com.aliyun.core.annotation.Validation(required = true)
    private String category;

    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("PerformanceLevel")
    private String performanceLevel;

    @com.aliyun.core.annotation.NameInMap("Size")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer size;

    private SystemDisk(Builder builder) {
        this.category = builder.category;
        this.count = builder.count;
        this.performanceLevel = builder.performanceLevel;
        this.size = builder.size;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SystemDisk create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return category
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * @return count
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     * @return performanceLevel
     */
    public String getPerformanceLevel() {
        return this.performanceLevel;
    }

    /**
     * @return size
     */
    public Integer getSize() {
        return this.size;
    }

    public static final class Builder {
        private String category; 
        private Integer count; 
        private String performanceLevel; 
        private Integer size; 

        private Builder() {
        } 

        private Builder(SystemDisk model) {
            this.category = model.category;
            this.count = model.count;
            this.performanceLevel = model.performanceLevel;
            this.size = model.size;
        } 

        /**
         * <p>The disk category. Valid values:</p>
         * <ul>
         * <li>cloud_efficiency: Ultra disk.</li>
         * <li>cloud_ssd: Standard SSD.</li>
         * <li>cloud_essd: ESSD.</li>
         * <li>cloud: Basic disk.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud_essd</p>
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * <p>The number of system cloud disks per node. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <p>The settings for the performance level (PL) when an ESSD is used as the system cloud disk. Valid values:</p>
         * <ul>
         * <li>PL0: A single disk delivers up to 10,000 random read/write IOPS.</li>
         * <li>PL1 (default): A single disk delivers up to 50,000 random read/write IOPS.</li>
         * <li>PL2: A single disk delivers up to 100,000 random read/write IOPS.</li>
         * <li>PL3: A single disk delivers up to 1,000,000 random read/write IOPS.</li>
         * </ul>
         * <p>Default value: PL1.</p>
         * 
         * <strong>example:</strong>
         * <p>PL1</p>
         */
        public Builder performanceLevel(String performanceLevel) {
            this.performanceLevel = performanceLevel;
            return this;
        }

        /**
         * <p>The size of the disk. Unit: GB.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder size(Integer size) {
            this.size = size;
            return this;
        }

        public SystemDisk build() {
            return new SystemDisk(this);
        } 

    } 

}
