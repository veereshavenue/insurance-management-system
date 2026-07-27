import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HeaderComponent } from './components/header/header.component';
import { NavbarComponent } from './components/navbar/navbar.component';
import { HeroComponent } from './components/hero/hero.component';
import { WhyChooseUsComponent } from './components/why-choose-us/why-choose-us.component';
import { StatisticsComponent } from './components/statistics/statistics.component';
import { AnnouncementsComponent } from './components/announcements/announcements.component';
import { FooterComponent } from './components/footer/footer.component';
import { RouterModule } from '@angular/router';



@NgModule({
  declarations: [
    HeaderComponent,
    NavbarComponent,
    HeroComponent,
    WhyChooseUsComponent,
    StatisticsComponent,
    AnnouncementsComponent,
    FooterComponent
  ],
  imports: [
    CommonModule,
    RouterModule
  ],
  exports: [
    HeaderComponent,
    NavbarComponent,
    HeroComponent,
    WhyChooseUsComponent,
    StatisticsComponent,
    AnnouncementsComponent,
    FooterComponent
  ]
})
export class SharedModule { }
