// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link DownloadControlFileTypeGroup} extends {@link TeaModel}
 *
 * <p>DownloadControlFileTypeGroup</p>
 */
public class DownloadControlFileTypeGroup extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Category")
    private String category;

    @com.aliyun.core.annotation.NameInMap("Count")
    private Integer count;

    @com.aliyun.core.annotation.NameInMap("Model")
    private java.util.List<DownloadControlFileType> model;

    private DownloadControlFileTypeGroup(Builder builder) {
        this.category = builder.category;
        this.count = builder.count;
        this.model = builder.model;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlFileTypeGroup create() {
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
     * @return model
     */
    public java.util.List<DownloadControlFileType> getModel() {
        return this.model;
    }

    public static final class Builder {
        private String category; 
        private Integer count; 
        private java.util.List<DownloadControlFileType> model; 

        private Builder() {
        } 

        private Builder(DownloadControlFileTypeGroup model) {
            this.category = model.category;
            this.count = model.count;
            this.model = model.model;
        } 

        /**
         * Category.
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * Count.
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * Model.
         */
        public Builder model(java.util.List<DownloadControlFileType> model) {
            this.model = model;
            return this;
        }

        public DownloadControlFileTypeGroup build() {
            return new DownloadControlFileTypeGroup(this);
        } 

    } 

}
