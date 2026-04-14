# youan-base-archetype

## 使用步骤
1. 点击使用maven插件中archetype下的create-from-project
2. 修改target目录下的源码
```
修改pom.xml，增加仓库地址
    <distributionManagement>
        <repository>
            <id>loongxi</id>
            <name>local private nexus</name>
            <url>http://1.15.116.161:8081/repository/loongxi/</url>
        </repository>
        <snapshotRepository>
            <id>loongxi-snapshots</id>
            <name>local private nexus snapshots</name>
            <url>http://1.15.116.161:8081/repository/loongxi-SNAPSHOT/</url>
        </snapshotRepository>
    </distributionManagement>
```
3.进入项目的target目录下，删除idea相关数据，执行mvn install deploy命令


> 2022/8/30 0.0.5.RELEASE

> 2022/10/26 0.0.6.RELEASE 升级bladex到3.0.1.RELEASE

> 2023/7/3 0.0.7.RELEASE 升级bladex到3.1.1.RELEASE

> 2024/3/6 0.0.7.RELEASE 升级bladex到3.1.1.RELEASE,修改生成的包名

> 2024/3/7 0.0.8.RELEASE 升级bladex到3.4.0.RELEASE,修改生成的包名

> 2024/7/12 4.0.1.RELEASE 升级bladex到4.0.1.RELEASE

> 2024/7/22 4.1.0.RELEASE 升级bladex到4.1.0.RELEASE

> 2024/10/22 4.2.0.RELEASE 升级bladex到4.2.0.RELEASE
