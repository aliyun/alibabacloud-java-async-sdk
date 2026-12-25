// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link CrawlerType} extends {@link TeaModel}
 *
 * <p>CrawlerType</p>
 */
public class CrawlerType extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DisplayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("SupportedEntityTypes")
    private java.util.List<SupportedEntityTypes> supportedEntityTypes;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private CrawlerType(Builder builder) {
        this.displayName = builder.displayName;
        this.supportedEntityTypes = builder.supportedEntityTypes;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CrawlerType create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return supportedEntityTypes
     */
    public java.util.List<SupportedEntityTypes> getSupportedEntityTypes() {
        return this.supportedEntityTypes;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String displayName; 
        private java.util.List<SupportedEntityTypes> supportedEntityTypes; 
        private String type; 

        private Builder() {
        } 

        private Builder(CrawlerType model) {
            this.displayName = model.displayName;
            this.supportedEntityTypes = model.supportedEntityTypes;
            this.type = model.type;
        } 

        /**
         * <p>The display name of the metadata crawler.</p>
         * 
         * <strong>example:</strong>
         * <p>Data Lake Formation</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The supported entity types. The entity types are sorted based on the declaration order.</p>
         */
        public Builder supportedEntityTypes(java.util.List<SupportedEntityTypes> supportedEntityTypes) {
            this.supportedEntityTypes = supportedEntityTypes;
            return this;
        }

        /**
         * <p>The identifier of the metadata crawler type. Valid values:</p>
         * <ul>
         * <li><code>maxcompute</code></li>
         * <li><code>dlf</code></li>
         * <li><code>hms</code>: This type of crawler can be used to collect metadata from E-MapReduce (EMR) and CDH Hive clusters.</li>
         * <li><code>holo</code></li>
         * <li><code>mysql</code></li>
         * <li><code>oracle</code></li>
         * <li><code>postgresql</code></li>
         * <li><code>sqlserver</code></li>
         * <li><code>analyticdb_for_mysql</code></li>
         * <li><code>ads</code></li>
         * <li><code>hybriddb_for_postgresql</code></li>
         * <li><code>ots</code></li>
         * <li><code>clickhouse</code></li>
         * <li><code>starrocks</code>: This type of crawler can be used to query metadata entities only in internal catalogs.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>dlf</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public CrawlerType build() {
            return new CrawlerType(this);
        } 

    } 

    /**
     * 
     * {@link CrawlerType} extends {@link TeaModel}
     *
     * <p>CrawlerType</p>
     */
    public static class SupportedEntityTypes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Optional")
        private Boolean optional;

        @com.aliyun.core.annotation.NameInMap("ParentSubType")
        private String parentSubType;

        @com.aliyun.core.annotation.NameInMap("SubType")
        private String subType;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private SupportedEntityTypes(Builder builder) {
            this.optional = builder.optional;
            this.parentSubType = builder.parentSubType;
            this.subType = builder.subType;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SupportedEntityTypes create() {
            return builder().build();
        }

        /**
         * @return optional
         */
        public Boolean getOptional() {
            return this.optional;
        }

        /**
         * @return parentSubType
         */
        public String getParentSubType() {
            return this.parentSubType;
        }

        /**
         * @return subType
         */
        public String getSubType() {
            return this.subType;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Boolean optional; 
            private String parentSubType; 
            private String subType; 
            private String type; 

            private Builder() {
            } 

            private Builder(SupportedEntityTypes model) {
                this.optional = model.optional;
                this.parentSubType = model.parentSubType;
                this.subType = model.subType;
                this.type = model.type;
            } 

            /**
             * <p>Specifies whether the entity type is optional.</p>
             * <p>For example, whether the schema level of the MaxCompute crawler type is optional depends on whether the three-layer model is enabled for a MaxCompute project.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder optional(Boolean optional) {
                this.optional = optional;
                return this;
            }

            /**
             * <p>The subtype of the parent entity. If the subtype does not exist, null is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>database</p>
             */
            public Builder parentSubType(String parentSubType) {
                this.parentSubType = parentSubType;
                return this;
            }

            /**
             * <p>The identifier of the entity subtype. Valid values: <code>catalog, database, schema, table, and column</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>table</p>
             */
            public Builder subType(String subType) {
                this.subType = subType;
                return this;
            }

            /**
             * <p>The identifier of the entity type. The value of this parameter varies based on the type of the metadata crawler. Configure this parameter in the <code>${Crawler type}-${Subtype}</code> format.</p>
             * 
             * <strong>example:</strong>
             * <p>dlf-table</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public SupportedEntityTypes build() {
                return new SupportedEntityTypes(this);
            } 

        } 

    }
}
